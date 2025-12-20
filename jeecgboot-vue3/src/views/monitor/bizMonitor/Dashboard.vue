<template>
  <div class="p-4">
    <a-card :bordered="false" style="height: 100%">
      <template #extra>
        <a-button type="primary" @click="handleRefresh" preIcon="ant-design:sync-outlined">
          刷新数据
        </a-button>
      </template>
      <div class="mb-4">
        <h2>实时业务看板</h2>
        <p>上次更新时间：{{ lastUpdateTime }}</p>
      </div>

      <!-- 业务指标卡片 -->
      <div class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-4 mb-6">
        <a-card v-for="metric in metrics" :key="metric.code" size="small">
          <div class="flex items-center justify-between">
            <div>
              <div class="text-sm text-gray-500">{{ metric.name }}</div>
              <div class="text-2xl font-bold mt-1">{{ metric.value }}{{ metric.unit }}</div>
            </div>
            <div class="text-3xl">{{ metric.icon }}</div>
          </div>
        </a-card>
      </div>

      <!-- 业务链路拓扑图 -->
      <a-card title="业务链路拓扑" size="small" class="mb-6">
        <div id="bizTopology" style="height: 400px;"></div>
      </a-card>

      <!-- 业务异常日志 -->
      <a-card title="最近业务异常日志" size="small">
        <BasicTable @register="registerTable" :dataSource="errorLogs">
          <template #level="{ record }">
            <a-tag :color="getLevelColor(record.level)">{{ record.level }}</a-tag>
          </template>
        </BasicTable>
      </a-card>
    </a-card>
  </div>
</template>

<script lang="ts" name="biz-monitor-dashboard" setup>
  import { ref, onMounted, onUnmounted } from 'vue';
  import { BasicTable, useTable } from '/@/components/Table';
  import { useMessage } from '/@/hooks/web/useMessage';
  import dayjs from 'dayjs';
  import * as echarts from 'echarts';

  const { createMessage } = useMessage();
  const lastUpdateTime = ref('');
  let intervalId: any = null;

  // 业务指标数据
  const metrics = ref([
    { code: 'todayOrders', name: '今日订单量', value: 0, unit: '单', icon: '📦' },
    { code: 'successRate', name: '订单成功率', value: '0%', unit: '', icon: '✅' },
    { code: 'userActivity', name: '用户活跃度', value: 0, unit: '人', icon: '👥' },
    { code: 'payErrorRate', name: '支付异常率', value: '0%', unit: '', icon: '💳' }
  ]);

  // 异常日志列配置
  const columns = [
    { title: '时间', dataIndex: 'time', width: 180 },
    { title: '业务类型', dataIndex: 'bizType', width: 120 },
    { title: '异常信息', dataIndex: 'message', ellipsis: true },
    { title: '紧急程度', dataIndex: 'level', width: 100, slot: 'level' }
  ];

  // 异常日志数据
  const errorLogs = ref([]);
  const [registerTable] = useTable({
    columns,
    showIndexColumn: true,
    bordered: true,
    pagination: false
  });

  // 获取级别颜色
  const getLevelColor = (level: string) => {
    const colorMap: Record<string, string> = {
      '紧急': 'red',
      '重要': 'orange',
      '一般': 'blue'
    };
    return colorMap[level] || 'default';
  };

  // 刷新数据
  const handleRefresh = () => {
    loadMetrics();
    loadErrorLogs();
    renderTopology();
  };

  // 加载业务指标
  const loadMetrics = () => {
    lastUpdateTime.value = dayjs().format('YYYY年MM月DD日 HH时mm分ss秒');
    // 模拟数据，实际应调用API
    metrics.value = [
      { code: 'todayOrders', name: '今日订单量', value: 1258, unit: '单', icon: '📦' },
      { code: 'successRate', name: '订单成功率', value: '99.2%', unit: '', icon: '✅' },
      { code: 'userActivity', name: '用户活跃度', value: 892, unit: '人', icon: '👥' },
      { code: 'payErrorRate', name: '支付异常率', value: '0.8%', unit: '', icon: '💳' }
    ];
  };

  // 加载异常日志
  const loadErrorLogs = () => {
    // 模拟数据，实际应调用API
    errorLogs.value = [
      { time: '2025-01-01 14:30:25', bizType: '支付', message: '支付网关超时', level: '紧急' },
      { time: '2025-01-01 14:28:12', bizType: '下单', message: '库存不足', level: '重要' },
      { time: '2025-01-01 14:25:47', bizType: '注册', message: '验证码发送失败', level: '一般' }
    ];
  };

  // 渲染业务拓扑图
  const renderTopology = () => {
    const chartDom = document.getElementById('bizTopology');
    if (!chartDom) return;
    const myChart = echarts.init(chartDom);
    const option = {
      series: [
        {
          type: 'graph',
          layout: 'force',
          data: [
            { name: '用户注册', symbolSize: 80, itemStyle: { color: '#52c41a' } },
            { name: '商品浏览', symbolSize: 80, itemStyle: { color: '#52c41a' } },
            { name: '下单', symbolSize: 80, itemStyle: { color: '#52c41a' } },
            { name: '支付', symbolSize: 80, itemStyle: { color: '#ff4d4f' } },
            { name: '发货', symbolSize: 80, itemStyle: { color: '#52c41a' } }
          ],
          links: [
            { source: '用户注册', target: '商品浏览' },
            { source: '商品浏览', target: '下单' },
            { source: '下单', target: '支付' },
            { source: '支付', target: '发货' }
          ],
          label: { show: true, fontSize: 14 },
          roam: true,
          draggable: true
        }
      ]
    };
    myChart.setOption(option);
  };

  onMounted(() => {
    handleRefresh();
    // 每30秒自动刷新
    intervalId = setInterval(handleRefresh, 30000);
  });

  onUnmounted(() => {
    if (intervalId) {
      clearInterval(intervalId);
    }
  });
</script>
