<template>
  <div class="jeecg-demo-layout">
    <a-card :bordered="false">
      <!-- 查询区域 -->
      <div class="table-page-search-wrapper">
        <a-form layout="inline" :model="queryParam" @keyup.enter="handleSearch">
          <a-row :gutter="[24, 0]">
            <a-col :md="6" :sm="8">
              <a-form-item label="商品名称" :labelCol="{span: 8}" :wrapperCol="{span: 16}">
                <a-input v-model:value="queryParam.goodsName" placeholder="请输入商品名称" />
              </a-form>-item>
            </a-col>
            <a-col :md="6" :sm="8">
              <a-form-item label="" :labelCol="{span: 0}" :wrapperCol="{span: 24}">
                <a-button type="primary" @click="handleSearch" icon="search">查询</a-button>
                <a-button style="margin-left: 8px" @click="handleReset">重置</a-button>
              </a-form-item>
            </a-col>
          </a-row>
        </a-form>
      </div>

      <!-- 工具栏 -->
      <div class="table-operator">
        <a-button type="primary" icon="plus" @click="handleAdd">新增</a-button>
        <a-button type="primary" icon="download" @click="handleExportXls">导出</a-button>
        <a-button type="primary" icon="import" @click="() => document.getElementById('import-excel')?.click()">导入</a-button>
        <input 
          id="import-excel" 
          type="file" 
          accept=".xls,.xlsx" 
          style="display: none" 
          @change="async (e) => {
            if (e.target.files && e.target.files[0]) {
              await handleImportXls(e.target.files[0]);
              e.target.value = '';
            }
          }"
        />
      </div>

      <!-- 表格区域 -->
      <div :class="{'table-operator': showTableTools}">
        <BasicTable
          v-loading="loading"
          :columns="columns"
          :dataSource="dataSource"
          :rowSelection="rowSelection"
          :pagination="paginationConfig"
          :scroll="scroll"
          @change="handleTableChange"
          @select="handleSelect"
          @selectAll="handleSelectAll"
        >
          <template #action="{ record }">
            <a-button size="small" type="primary" @click="handleEdit(record)">编辑</a-button>
            <a-button size="small" danger @click="handleDelete(record.id)">删除</a-button>
          </template>
        </BasicTable>
      </div>

      <!-- 新增/编辑表单 -->
      <a-modal
        v-model:visible="modalVisible"
        :title="modalTitle"
        width="600px"
        @ok="handleModalOk"
        @cancel="handleModalCancel"
      >
        <a-form
          ref="formRef"
          :model="formData"
          :rules="formRules"
          layout="vertical"
        >
          <a-form-item label="商品名称" name="goodsName">
            <a-input v-model:value="formData.goodsName" placeholder="请输入商品名称" />
          </a-form-item>
          <a-form-item label="销售单价" name="price">
            <a-input-number v-model:value="formData.price" :precision="2" :min="0" placeholder="请输入销售单价" />
          </a-form-item>
          <a-form-item label="成本价" name="costPrice">
          <a-input-number v-model:value="formData.costPrice" :precision="2" :min="0" placeholder="请输入成本价" />
        </a-form-item>
        <a-form-item label="商品描述" name="description">
            <a-input v-model:value="formData.description" placeholder="请输入商品描述" type="textarea" :rows="3" />
          </a-form-item>
        </a-form
      </a-modal>
    </a-card>
  </div>
</template>

<script lang="ts" setup>
import { ref, reactive, onMounted } from 'vue';
import { BasicTable } from '/@/components/Table';
import { useMessage } from '/@/hooks/web/useMessage';
import { XcGoods } from '/@/api/xiaochi/model/xiaochiModel';
import { xcGoodsApi } from '/@/api/xiaochi/xiaochi.api';
import { AButton, ACard, AForm, AFormItem, AInput, AInputNumber, AModal, ARow, ACol } from 'ant-design-vue';
import { exportXls, importXls } from '/@/utils/jeecg/demo/JDemoMethods';
import { usePermission } from '/@/hooks/web/usePermission';

const { hasPermission } = usePermission();
const message = useMessage();
const { t } = useI18n();

// 表格数据
const loading = ref(false);
const dataSource = ref([]);
const selectedRowKeys = ref([]);
const selectedRows = ref([]);
const showTableTools = ref(true);

// 查询参数
const queryParam = reactive({
  goodsName: '',
});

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
    title: '商品名称',
    dataIndex: 'goodsName',
    key: 'goodsName',
  },
  {
    title: '销售单价',
    dataIndex: 'price',
    key: 'price',
    valueType: 'money',
  },
  {
    title: '成本价',
    dataIndex: 'costPrice',
    key: 'costPrice',
    valueType: 'money',
  },
  {
    title: '商品描述',
    dataIndex: 'description',
    key: 'description',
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
    width: 150,
    slots: { customRender: 'action' },
  },
];

// 滚动配置
const scroll = {
  x: 1200,
};

// 行选择配置
const rowSelection = {
  selectedRowKeys: selectedRowKeys.value,
  onChange: (selectedRowKeys, selectedRows) => {
    selectedRowKeys.value = selectedRowKeys;
    selectedRows.value = selectedRows;
  },
};

// 表单配置
const modalVisible = ref(false);
const modalTitle = ref('');
const formRef = ref();
const formData = reactive({
  id: '',
  goodsName: '',
  price: 0,
  costPrice: 0,
  description: '',
});

const formRules = {
  goodsName: [{ required: true, message: '请输入商品名称', trigger: 'blur' }],
  price: [{ required: true, message: '请输入销售单价', trigger: 'blur' }],
  costPrice: [{ required: true, message: '请输入成本价', trigger: 'blur' }],
};

// token配置
const tokenHeader = reactive({
  'X-Access-Token': localStorage.getItem('token') || '',
});

// 初始化表格数据
const initData = async () => {
  loading.value = true;
  try {
    const { current, pageSize } = paginationConfig;
    const result = await xcGoodsApi.getList({ ...queryParam, pageNo: current, pageSize });
    dataSource.value = result.result.records || [];
    paginationConfig.total = result.result.total || 0;
  } catch (error) {
    message.error('获取数据失败');
    console.error('获取商品列表失败:', error);
  } finally {
    loading.value = false;
  }
};

// 搜索
const handleSearch = () => {
  paginationConfig.current = 1;
  initData();
};

// 重置
const handleReset = () => {
  Object.keys(queryParam).forEach(key => {
    queryParam[key] = '';
  });
  handleSearch();
};

// 表格变化处理
const handleTableChange = (pagination: any) => {
  paginationConfig.current = pagination.current;
  paginationConfig.pageSize = pagination.pageSize;
  initData();
};

// 选择行处理
const handleSelect = (newSelectedRowKeys: string[], newSelectedRows: XcGoods[]) => {
  selectedRowKeys.value = newSelectedRowKeys;
  selectedRows.value = newSelectedRows;
};

// 全选处理
const handleSelectAll = (newSelectedRowKeys: string[], newSelectedRows: XcGoods[]) => {
  selectedRowKeys.value = newSelectedRowKeys;
  selectedRows.value = newSelectedRows;
};

// 全选处理
const handleSelectAll = (selectedRowKeys, selectedRows) => {
  selectedRowKeys.value = selectedRowKeys;
  selectedRows.value = selectedRows;
};

// 新增
const handleAdd = () => {
  modalTitle.value = '新增商品';
  formData.id = '';
  formData.goodsName = '';
  formData.price = 0;
  formData.costPrice = 0;
  formData.description = '';
  modalVisible.value = true;
};

// 编辑
const handleEdit = (record: XcGoods) => {
  modalTitle.value = '编辑商品';
  Object.assign(formData, record);
  modalVisible.value = true;
};

// 删除
const handleDelete = async (id: string) => {
  try {
    const result = await xcGoodsApi.delete(id);
    if (result.success) {
      message.success('删除成功');
      initData();
    } else {
      message.error(result.message || '删除失败');
    }
  } catch (error) {
    message.error('删除失败');
    console.error('删除商品失败:', error);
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
    const result = await xcGoodsApi.batchDelete(ids);
    if (result.success) {
      message.success('批量删除成功');
      selectedRowKeys.value = [];
      selectedRows.value = [];
      await initData();
    } else {
      message.error(result.message || '批量删除失败');
    }
  } catch (error) {
    message.error('批量删除失败');
    console.error('批量删除商品失败:', error);
  }
};

// 模态框确认
const handleModalOk = async () => {
  if (!formRef.value) return;
  try {
    await formRef.value.validate();
    let result;
    if (formData.id) {
      result = await xcGoodsApi.edit(formData);
    } else {
      result = await xcGoodsApi.add(formData);
    }
    if (result.success) {
      message.success(formData.id ? '编辑成功' : '新增成功');
      modalVisible.value = false;
      initData();
    } else {
      message.error(result.message || (formData.id ? '编辑失败' : '新增失败'));
    }
  } catch (error: any) {
    if (error?.errorFields?.length) {
      return;
    }
    message.error(formData.id ? '编辑失败' : '新增失败');
  }
};

// 模态框取消
const handleModalCancel = () => {
  modalVisible.value = false;
  if (formRef.value) {
    formRef.value.resetFields();
  }
};

// 导出
const handleExportXls = (selected: boolean = false) => {
  const ids = selected && selectedRowKeys.value.length > 0 ? selectedRowKeys.value.join(',') : '';
  exportXls(xcGoodsApi.getList, { ...queryParam, ids }, '商品列表');
};

// 导入
const handleImportXls = async (file: File) => {
  const result = await importXls(file, 'xiaochi/xcGoods/importExcel');
  if (result) {
    message.success('导入成功');
    initData();
  }
  return false; // 阻止自动上传
};

// 组件挂载时初始化数据
onMounted(() => {
  initData();
});
</script>

<style scoped>
.jeecg-demo-layout {
  padding: 24px;
  background: #fff;
  min-height: calc(100vh - 50px);
}

.table-page-search-wrapper {
  padding: 20px 0;
}

.table-operator {
  margin-bottom: 20px;
}
</style>