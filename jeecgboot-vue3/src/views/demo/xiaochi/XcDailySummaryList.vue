<template>
  <div class="jeecg-demo-layout">
    <a-card :bordered="false">
      <!-- 快捷操作区 -->
      <div class="quick-actions">
        <a-form layout="inline" :model="formData">
          <a-form-item label="日期">
            <a-date-picker v-model:value="datePicker" format="YYYY-MM-DD" @change="onDateChange" />
          </a-form-item>
          <a-form-item>
            <a-button type="primary" @click="handleViewSummary">查看汇总</a-button>
            <a-button style="margin-left: 10px" @click="handleRegenerateSummary">重新生成汇总</a-button>
            <a-button style="margin-left: 10px" @click="handleGenerateToday">生成今日汇总</a-button>
          </a-form-item>
        </a-form>
      </div>

      <!-- 汇总详情展示 -->
      <div v-if="currentSummary" class="summary-detail-card">
        <a-card title="当日汇总数据" class="summary-card">
          <div class="summary-stats">
            <div class="stat-item">
              <span class="stat-label">销售总额</span>
              <span class="stat-value">¥{{ currentSummary.totalSales }}</span>
            </div>
            <div class="stat-item">
              <span class="stat-label">总毛利</span>
              <span class="stat-value profit">¥{{ currentSummary.totalProfit }}</span>
            </div>
            <div class="stat-item">
              <span class="stat-label">销售数量</span>
              <span class="stat-value">{{ currentSummary.totalCount }}</span>
            </div>
            <div class="stat-item">
              <span class="stat-label">汇总日期</span>
              <span class="stat-value">{{ formatDate(currentSummary.summaryDate) }}</span>
            </div>
          </div>
        </a-card>

        <!-- 热销商品 -->
        <a-card title="热销商品TOP5" class="summary-card">
          <a-table
            :columns="topGoodsColumns"
            :dataSource="topSellingGoods"
            :pagination="false"
            size="small"
          >
          </a-table>
        </a-card>
      </div>

      <!-- 汇总列表查询 -->
      <h3 style="margin-top: 30px;">历史汇总记录</h3>
      <div class="table-page-search-wrapper">
        <a-form layout="inline" :model="queryParam" @keyup.enter="handleSearch">
          <a-row :gutter="[24, 0]">
            <a-col :md="8" :sm="8">
              <a-form-item label="日期范围" :labelCol="{span: 8}" :wrapperCol="{span: 16}">
                <a-range-picker v-model:value="dateRange" />
              </a-form-item>
            </a-col>
            <a-col :md="4" :sm="8">
              <a-form-item label="" :labelCol="{span: 0}" :wrapperCol="{span: 24}">
                <a-button type="primary" @click="handleSearch" icon="search">查询</a-button>
                <a-button style="margin-left: 8px" @click="handleReset">重置</a-button>
              </a-form-item>
            </a-col>
          </a-row>
        </a-form>
      </div>

      <BasicTable
        v-loading="loading"
        :columns="columns"
        :dataSource="summaryList"
        :rowSelection="rowSelection"
        :pagination="paginationConfig"
        :scroll="scroll"
        @change="handleTableChange"
        @select="handleSelect"
        @selectAll="handleSelectAll"
      >
        <template #action="{ record }">
          <a-button size="small" @click="viewDetail(record.summaryDate)">查看详情</a-button>
          <a-button size="small" danger style="margin-left: 8px" @click="handleDelete(record.id)">删除</a-button>
        </template>
      </BasicTable>
    </a-card>
  </div>
</template>

<script lang="ts" setup>
import { ref, reactive, onMounted } from 'vue';
import { BasicTable } from '/@/components/Table';
import { useMessage } from '/@/hooks/web/useMessage';
import { XcDailySummary } from '/@/api/xiaochi/model/xiaochiModel';
import { xcDailySummaryApi, xcSalesApi } from '/@/api/xiaochi/xiaochi.api';
import { AButton, ACard, AForm, AFormItem, ADatePicker, ARow, ACol, ARangePicker, ATable } from 'ant-design-vue';

const message = useMessage();

// 表单数据
const formData = reactive({
  summaryDate: '',
});

// 日期选择器
const datePicker = ref();

// 当前查看的汇总详情
const currentSummary = ref<XcDailySummary | null>(null);
const topSellingGoods = ref<any[]>([]);

// 查询参数
const queryParam = reactive({
  // 日期范围通过 dateRange 控制
});
const dateRange = ref([]);

// 汇总列表
const loading = ref(false);
const summaryList = ref<XcDailySummary[]>([]);
const selectedRowKeys = ref<string[]>([]);
const selectedRows = ref<XcDailySummary[]>([]);

// 分页配置
const paginationConfig = reactive({
  current: 1,
  pageSize: 10,
  total: 0,
  showSizeChanger: true,
  showTotal: (total, range) => `${range[0]}-${range[1]}条，共${total}条`,
});

// 表格列配置
const columns = [
  {
    title: '汇总日期',
    dataIndex: 'summaryDate',
    key: 'summaryDate',
    valueType: 'date',
  },
  {
    title: '销售总额',
    dataIndex: 'totalAmount',
    key: 'totalAmount',
    valueType: 'money',
  },
  {
    title: '总毛利',
    dataIndex: 'totalProfit',
    key: 'totalProfit',
    valueType: 'money',
  },
  {
    title: '销售数量',
    dataIndex: 'totalCount',
    key: 'totalCount',
  },
  {
    title: '创建时间',
    dataIndex: 'createTime',
    key: 'createTime',
    valueType: 'dateTime',
  },
  {
    title: '操作',
    key: 'action',
    width: 200,
    slots: { customRender: 'action' },
  },
];

// 热销商品表格列
const topGoodsColumns = [
  {
    title: '排名',
    dataIndex: 'rank',
    key: 'rank',
    width: 60,
  },
  {
    title: '商品名称',
    dataIndex: 'goodsName',
    key: 'goodsName',
  },
  {
    title: '销售数量',
    dataIndex: 'quantity',
    key: 'quantity',
  },
  {
    title: '销售金额',
    dataIndex: 'amount',
    key: 'amount',
    valueType: 'money',
  },
];

// 滚动配置
const scroll = {
  x: 1000,
};

// 行选择配置
const rowSelection = {
  selectedRowKeys: selectedRowKeys.value,
  onChange: (selectedRowKeys, selectedRows) => {
    selectedRowKeys.value = selectedRowKeys;
    selectedRows.value = selectedRows;
  },
};

// 格式化日期
const formatDate = (date: string) => {
  if (!date) return '';
  return date.split(' ')[0];
};

// 日期选择变化
const onDateChange = (date: any) => {
  if (date) {
    formData.summaryDate = date.format('YYYY-MM-DD');
  } else {
    formData.summaryDate = '';
  }
};

// 查看汇总详情
const handleViewSummary = async () => {
  if (!formData.summaryDate && !datePicker.value) {
    message.warning('请选择日期');
    return;
  }
  
  const date = formData.summaryDate || datePicker.value.format('YYYY-MM-DD');
  await viewDetail(date);
};

// 查看详情
const viewDetail = async (date: string) => {
  try {
    // 查询汇总记录
    const result = await xcDailySummaryApi.getByDate(date);
    if (result.success && result.result) {
      currentSummary.value = result.result;
      
      // 解析热销商品JSON字符串
      try {
        const topGoodsData = JSON.parse(result.result.bestSellingGoods || '[]');
        topSellingGoods.value = topGoodsData.map((item: any, index: number) => ({
          ...item,
          key: index + 1,
          rank: index + 1
        }));
      } catch (e) {
        topSellingGoods.value = [];
      }
    } else {
      message.info('该日期暂无汇总数据');
      currentSummary.value = null;
      topSellingGoods.value = [];
    }
  } catch (error) {
    message.error('获取汇总详情失败');
    console.error('获取汇总详情失败:', error);
  }
};

// 重新生成汇总
const handleRegenerateSummary = async () => {
  if (!formData.summaryDate && !datePicker.value) {
    message.warning('请选择日期');
    return;
  }
  
  const date = formData.summaryDate || datePicker.value.format('YYYY-MM-DD');
  
  try {
    const result = await xcDailySummaryApi.regenerateSummary(date);
    if (result.success) {
      message.success('汇总数据重新生成成功');
      // 重新查看该日期的汇总
      await viewDetail(date);
      // 刷新列表
      handleSearch();
    } else {
      message.error(result.message || '汇总数据重新生成失败');
    }
  } catch (error) {
    message.error('汇总数据重新生成失败');
    console.error('重新生成汇总失败:', error);
  }
};

// 生成今日汇总
const handleGenerateToday = async () => {
  try {
    // 设置为今天的日期
    const today = new Date();
    const todayStr = today.toISOString().split('T')[0];
    
    const result = await xcSalesApi.generateSummary(todayStr);
    if (result.success) {
      message.success('今日汇总生成成功');
      
      // 设置日期选择器为今天
      datePicker.value = today;
      formData.summaryDate = todayStr;
      
      // 查看今日汇总
      await viewDetail(todayStr);
      // 刷新列表
      handleSearch();
    } else {
      message.error(result.message || '今日汇总生成失败');
    }
  } catch (error) {
    message.error('今日汇总生成失败');
    console.error('生成今日汇总失败:', error);
  }
};

// 加载汇总列表
const loadSummaryList = async () => {
  loading.value = true;
  try {
    const { current, pageSize } = paginationConfig;
    const params: any = { pageNo: current, pageSize };
    
    // 添加日期范围参数
    if (dateRange.value && dateRange.value.length === 2) {
      params.startDate = dateRange.value[0].format('YYYY-MM-DD');
      params.endDate = dateRange.value[1].format('YYYY-MM-DD');
    }
    
    const result = await xcDailySummaryApi.getList(params);
    summaryList.value = result.result.records || [];
    paginationConfig.total = result.result.total || 0;
  } catch (error) {
    message.error('获取汇总列表失败');
    console.error('获取汇总列表失败:', error);
  } finally {
    loading.value = false;
  }
};

// 搜索
const handleSearch = () => {
  paginationConfig.current = 1;
  loadSummaryList();
};

// 重置
const handleReset = () => {
  dateRange.value = [];
  handleSearch();
};

// 表格变化处理
const handleTableChange = (pagination: any) => {
  paginationConfig.current = pagination.current;
  paginationConfig.pageSize = pagination.pageSize;
  loadSummaryList();
};

// 选择行处理
const handleSelect = (newSelectedRowKeys: string[], newSelectedRows: XcDailySummary[]) => {
  selectedRowKeys.value = newSelectedRowKeys;
  selectedRows.value = newSelectedRows;
};

// 全选处理
const handleSelectAll = (newSelectedRowKeys: string[], newSelectedRows: XcDailySummary[]) => {
  selectedRowKeys.value = newSelectedRowKeys;
  selectedRows.value = newSelectedRows;
};

// 删除汇总记录
const handleDelete = async (id: string) => {
  try {
    const result = await xcDailySummaryApi.delete(id);
    if (result.success) {
      message.success('删除成功');
      handleSearch();
      // 如果删除的是当前查看的记录，清空详情
      if (currentSummary.value && currentSummary.value.id === id) {
        currentSummary.value = null;
        topSellingGoods.value = [];
      }
    } else {
      message.error(result.message || '删除失败');
    }
  } catch (error) {
    message.error('删除失败');
    console.error('删除汇总记录失败:', error);
  }
};

// 批量删除
const handleBatchDelete = async () => {
  if (selectedRowKeys.value.length === 0) {
    message.warning('请选择要删除的记录');
    return;
  }
  try {
    const ids = selectedRowKeys.value.join(',');
    const result = await xcDailySummaryApi.batchDelete(ids);
    if (result.success) {
      message.success('批量删除成功');
      selectedRowKeys.value = [];
      selectedRows.value = [];
      handleSearch();
    } else {
      message.error(result.message || '批量删除失败');
    }
  } catch (error) {
    message.error('批量删除失败');
    console.error('批量删除汇总记录失败:', error);
  }
};

// 组件挂载时加载数据
onMounted(() => {
  handleSearch();
  // 设置默认日期为今天
  const today = new Date();
  datePicker.value = today;
  formData.summaryDate = today.toISOString().split('T')[0];
});
</script>

<style scoped>
.jeecg-demo-layout {
  padding: 24px;
  background: #fff;
  min-height: calc(100vh - 50px);
}

.quick-actions {
  margin-bottom: 20px;
  background: #f5f5f5;
  padding: 20px;
  border-radius: 8px;
}

.summary-detail-card {
  margin-bottom: 30px;
}

.summary-card {
  margin-bottom: 20px;
}

.summary-stats {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
  gap: 20px;
}

.stat-item {
  text-align: center;
  padding: 15px;
  background: #fafafa;
  border-radius: 8px;
}

.stat-label {
  display: block;
  font-size: 14px;
  color: #666;
  margin-bottom: 8px;
}

.stat-value {
  display: block;
  font-size: 24px;
  font-weight: bold;
  color: #1890ff;
}

.stat-value.profit {
  color: #52c41a;
}

.table-page-search-wrapper {
  padding: 20px 0;
}

/* 移动端适配 */
@media (max-width: 768px) {
  .jeecg-demo-layout {
    padding: 10px;
  }
  
  .quick-actions .ant-form-item {
    margin-bottom: 15px;
  }
  
  .summary-stats {
    grid-template-columns: 1fr;
  }
}
</style>