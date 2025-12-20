<template>
  <div class="p-4">
    <a-card :bordered="false" style="height: 100%">
      <template #extra>
        <a-button type="primary" @click="handleAdd" preIcon="ant-design:plus-outlined">
          新增规则
        </a-button>
      </template>
      <div class="mb-4">
        <h2>预警规则配置</h2>
      </div>

      <BasicTable @register="registerTable">
        <template #action="{ record }">
          <TableAction :actions="getTableAction(record)" />
        </template>
        <template #notifyType="{ record }">
          <a-tag v-for="type in record.notifyType.split(',')" :key="type">
            {{ getNotifyTypeName(type) }}
          </a-tag>
        </template>
        <template #level="{ record }">
          <a-tag :color="getLevelColor(record.level)">{{ record.level }}</a-tag>
        </template>
      </BasicTable>

      <!-- 新增/编辑弹窗 -->
      <Modal
        v-model:open="modalVisible"
        title="预警规则"
        @ok="handleOk"
        @cancel="handleCancel"
        width="800px"
      >
        <a-form layout="vertical">
          <a-form-item label="规则编码">
            <a-input v-model:value="ruleForm.ruleCode" placeholder="请输入规则编码" />
          </a-form-item>
          <a-form-item label="规则名称">
            <a-input v-model:value="ruleForm.ruleName" placeholder="请输入规则名称" />
          </a-form-item>
          <a-form-item label="关联指标编码">
            <a-input v-model:value="ruleForm.metricCode" placeholder="请输入关联指标编码" />
          </a-form-item>
          <a-form-item label="阈值类型">
            <a-select v-model:value="ruleForm.thresholdType" placeholder="请选择阈值类型">
              <a-select-option value="gt">大于</a-select-option>
              <a-select-option value="lt">小于</a-select-option>
              <a-select-option value="eq">等于</a-select-option>
            </a-select>
          </a-form-item>
          <a-form-item label="阈值">
            <a-input-number v-model:value="ruleForm.threshold" :style="{ width: '100%' }" />
          </a-form-item>
          <a-form-item label="预警级别">
            <a-select v-model:value="ruleForm.level" placeholder="请选择预警级别">
              <a-select-option value="紧急">紧急</a-select-option>
              <a-select-option value="重要">重要</a-select-option>
              <a-select-option value="一般">一般</a-select-option>
            </a-select>
          </a-form-item>
          <a-form-item label="通知方式">
            <a-checkbox-group v-model:value="notifyTypes">
              <a-checkbox value="wechat">微信</a-checkbox>
              <a-checkbox value="sms">短信</a-checkbox>
              <a-checkbox value="message">站内信</a-checkbox>
            </a-checkbox-group>
          </a-form-item>
          <a-form-item label="屏蔽开始时间">
            <a-time-picker v-model:value="blockStartTime" style="width: 100%" />
          </a-form-item>
          <a-form-item label="屏蔽结束时间">
            <a-time-picker v-model:value="blockEndTime" style="width: 100%" />
          </a-form-item>
        </a-form>
      </Modal>
    </a-card>
  </div>
</template>

<script lang="ts" name="biz-alert-rule" setup>
  import { ref, reactive } from 'vue';
  import { BasicTable, TableAction, useTable } from '/@/components/Table';
  import { Modal } from 'ant-design-vue';
  import { useMessage } from '/@/hooks/web/useMessage';

  const { createMessage } = useMessage();
  const modalVisible = ref(false);
  const ruleForm = reactive({});
  const notifyTypes = ref<string[]>([]);
  const blockStartTime = ref(null);
  const blockEndTime = ref(null);

  // 列配置
  const columns = [
    { title: '规则编码', dataIndex: 'ruleCode', width: 150 },
    { title: '规则名称', dataIndex: 'ruleName', ellipsis: true },
    { title: '关联指标', dataIndex: 'metricCode', width: 150 },
    { title: '阈值类型', dataIndex: 'thresholdType', width: 100 },
    { title: '阈值', dataIndex: 'threshold', width: 100 },
    { title: '预警级别', dataIndex: 'level', width: 100, slot: 'level' },
    { title: '通知方式', dataIndex: 'notifyType', width: 150, slot: 'notifyType' },
    { title: '屏蔽时段', dataIndex: 'blockTime', width: 150 },
    { title: '状态', dataIndex: 'status', width: 100 },
    { title: '操作', key: 'action', width: 150, slot: 'action' }
  ];

  const [registerTable] = useTable({
    columns,
    showIndexColumn: true,
    bordered: true,
    pagination: true
  });

  // 获取通知方式名称
  const getNotifyTypeName = (type: string) => {
    const typeMap: Record<string, string> = {
      'wechat': '微信',
      'sms': '短信',
      'message': '站内信'
    };
    return typeMap[type] || type;
  };

  // 获取级别颜色
  const getLevelColor = (level: string) => {
    const colorMap: Record<string, string> = {
      '紧急': 'red',
      '重要': 'orange',
      '一般': 'blue'
    };
    return colorMap[level] || 'default';
  };

  // 表格操作
  const getTableAction = (record: any) => {
    return [
      {
        label: '编辑',
        onClick: () => handleEdit(record)
      },
      {
        label: '删除',
        onClick: () => handleDelete(record)
      }
    ];
  };

  // 新增规则
  const handleAdd = () => {
    ruleForm.ruleCode = '';
    ruleForm.ruleName = '';
    ruleForm.metricCode = '';
    ruleForm.thresholdType = 'gt';
    ruleForm.threshold = 0;
    ruleForm.level = '一般';
    ruleForm.status = '1';
    notifyTypes.value = [];
    blockStartTime.value = null;
    blockEndTime.value = null;
    modalVisible.value = true;
  };

  // 编辑规则
  const handleEdit = (record: any) => {
    Object.assign(ruleForm, record);
    notifyTypes.value = record.notifyType ? record.notifyType.split(',') : [];
    modalVisible.value = true;
  };

  // 删除规则
  const handleDelete = (record: any) => {
    Modal.confirm({
      title: '确认删除',
      content: `确定要删除规则 ${record.ruleName} 吗？`,
      onOk: () => {
        createMessage.success('删除成功');
      }
    });
  };

  // 保存规则
  const handleOk = () => {
    ruleForm.notifyType = notifyTypes.value.join(',');
    ruleForm.blockTime = blockStartTime.value && blockEndTime.value
      ? `${blockStartTime.value.format('HH:mm')}-${blockEndTime.value.format('HH:mm')}`
      : '';
    createMessage.success('保存成功');
    modalVisible.value = false;
  };

  // 取消
  const handleCancel = () => {
    modalVisible.value = false;
  };
</script>
