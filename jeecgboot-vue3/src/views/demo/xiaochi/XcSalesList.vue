<template>
  <div class="jeecg-demo-layout">
    <a-card :bordered="false">
      <!-- 快速销售操作区域（适合手机）-->
      <div class="quick-sale-section">
        <h3>快速销售录入</h3>
        <a-form layout="vertical" :model="quickSaleForm" @keyup.enter="handleQuickSale">
          <a-form-item label="选择商品">
            <a-select v-model:value="quickSaleForm.goodsId" placeholder="请选择商品" style="width: 100%"
                        @change="onGoodsChange">
              <a-select-option v-for="item in goodsList" :key="item.id" :value="item.id">
                {{ item.goodsName }} - ¥{{ item.price }}
              </a-select-option>
            </a-select>
          </a-form-item>
          <a-form-item label="数量">
            <div class="quantity-control">
              <a-button type="default" @click="decreaseQuantity" :disabled="quickSaleForm.quantity <= 1">-</a-button>
              <span class="quantity-display">{{ quickSaleForm.quantity }}</span>
              <a-button type="default" @click="increaseQuantity">+</a-button>
            </div>
          </a-form-item>
          <a-form-item label="支付方式">
            <div class="payment-methods">
              <a-button 
                v-for="method in paymentMethods" 
                :key="method.value"
                :type="quickSaleForm.paymentMethod === method.value ? 'primary' : 'default'"
                @click="quickSaleForm.paymentMethod = method.value"
                style="margin-right: 10px; margin-bottom: 10px;"
              >
                {{ method.label }}
              </a-button>
            </div>
          </a-form-item>
          <a-form-item>
            <a-button type="primary" block size="large" @click="handleQuickSale">确认销售</a-button>
          </a-form-item>
        </a-form>
      </div>

      <!-- 销售记录列表 -->
      <h3 style="margin-top: 30px;">今日销售记录</h3>
      <BasicTable
        v-loading="loading"
        :columns="columns"
        :dataSource="todaySalesData"
        :pagination="false"
        :scroll="scroll"
      >
        <template #action="{ record }">
          <a-button size="small" danger @click="handleDelete(record.id)">删除</a-button>
        </template>
      </BasicTable>

      <!-- 历史记录查询 -->
      <h3 style="margin-top: 30px;">历史销售记录查询</h3>
      <div class="table-page-search-wrapper">
        <a-form layout="inline" :model="queryParam" @keyup.enter="handleSearch">
          <a-row :gutter="[24, 0]">
            <a-col :md="6" :sm="8">
              <a-form-item label="商品名称" :labelCol="{span: 8}" :wrapperCol="{span: 16}">
                <a-input v-model:value="queryParam.goodsName" placeholder="请输入商品名称" />
              </a-form-item>
            </a-col>
            <a-col :md="6" :sm="8">
              <a-form-item label="支付方式" :labelCol="{span: 8}" :wrapperCol="{span: 16}">
                <a-select v-model:value="queryParam.paymentMethod" placeholder="请选择支付方式">
                  <a-select-option v-for="method in paymentMethods" :key="method.value" :value="method.value">
                    {{ method.label }}
                  </a-select-option>
                </a-select>
              </a-form-item>
            </a-col>
            <a-col :md="8" :sm="8">
              <a-form-item label="销售时间范围" :labelCol="{span: 8}" :wrapperCol="{span: 16}">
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
        v-loading="historyLoading"
        :columns="columns"
        :dataSource="historySalesData"
        :rowSelection="rowSelection"
        :pagination="paginationConfig"
        :scroll="scroll"
        @change="handleTableChange"
        @select="handleSelect"
        @selectAll="handleSelectAll"
      >
        <template #action="{ record }">
          <a-button size="small" danger @click="handleDelete(record.id)">删除</a-button>
        </template>
      </BasicTable>
    </a-card>
  </div>
</template>

<script lang="ts" setup>
import { ref, reactive, onMounted, nextTick } from 'vue';
import { BasicTable } from '/@/components/Table';
import { useMessage } from '/@/hooks/web/useMessage';
import { XcSales, XcGoods } from '/@/api/xiaochi/model/xiaochiModel';
import { xcSalesApi, xcGoodsApi } from '/@/api/xiaochi/xiaochi.api';
import { AButton, ACard, AForm, AFormItem, AInput, ASelect, ASelectOption, ARow, ACol, ARangePicker } from 'ant-design-vue';

const message = useMessage();

// 支付方式选项
const paymentMethods = [
  { label: '微信', value: 'wechat' },
  { label: '现金', value: 'cash' },
  { label: '支付宝', value: 'alipay' },
];

// 快速销售表单
const quickSaleForm = reactive({
  goodsId: '',
  goodsName: '',
  price: 0,
  costPrice: 0,
  quantity: 1,
  paymentMethod: 'wechat',
});

// 商品列表（用于下拉选择）
const goodsList = ref<XcGoods[]>([]);

// 今日销售数据
const loading = ref(false);
const todaySalesData = ref<XcSales[]>([]);

// 历史销售数据
const historyLoading = ref(false);
const historySalesData = ref<XcSales[]>([]);
const selectedRowKeys = ref<string[]>([]);
const selectedRows = ref<XcSales[]>([]);

// 查询参数
const queryParam = reactive({
  goodsName: '',
  paymentMethod: '',
});
const dateRange = ref([]);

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
    title: '销售数量',
    dataIndex: 'quantity',
    key: 'quantity',
  },
  {
    title: '销售总额',
    dataIndex: 'totalAmount',
    key: 'totalAmount',
    valueType: 'money',
  },
  {
    title: '毛利',
    dataIndex: 'profit',
    key: 'profit',
    valueType: 'money',
  },
  {
    title: '支付方式',
    dataIndex: 'paymentMethod',
    key: 'paymentMethod',
    customRender: ({ text }) => {
      const method = paymentMethods.find(m => m.value === text);
      return method ? method.label : text;
    },
  },
  {
    title: '销售时间',
    dataIndex: 'saleTime',
    key: 'saleTime',
    valueType: 'dateTime',
  },
  {
    title: '操作',
    key: 'action',
    width: 100,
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

// 初始化商品列表
const initGoodsList = async () => {
  try {
    const result = await xcGoodsApi.getAllGoods();
    goodsList.value = result.result || [];
  } catch (error) {
    message.error('获取商品列表失败');
    console.error('获取商品列表失败:', error);
  }
};

// 初始化今日销售数据
const initTodaySales = async () => {
  loading.value = true;
  try {
    const result = await xcSalesApi.todaySales();
    todaySalesData.value = result.result || [];
  } catch (error) {
    message.error('获取今日销售记录失败');
    console.error('获取今日销售记录失败:', error);
  } finally {
    loading.value = false;
  }
};

// 初始化历史销售数据
const initHistorySales = async () => {
  historyLoading.value = true;
  try {
    const { current, pageSize } = paginationConfig;
    const params: any = { ...queryParam, pageNo: current, pageSize };
    
    // 添加日期范围参数
    if (dateRange.value && dateRange.value.length === 2) {
      params.startDate = dateRange.value[0].format('YYYY-MM-DD HH:mm:ss');
      params.endDate = dateRange.value[1].format('YYYY-MM-DD HH:mm:ss');
    }
    
    const result = await xcSalesApi.getList(params);
    historySalesData.value = result.result.records || [];
    paginationConfig.total = result.result.total || 0;
  } catch (error) {
    message.error('获取历史销售记录失败');
    console.error('获取历史销售记录失败:', error);
  } finally {
    historyLoading.value = false;
  }
};

// 商品选择变化处理
const onGoodsChange = (goodsId: string) => {
  const selectedGoods = goodsList.value.find(item => item.id === goodsId);
  if (selectedGoods) {
    quickSaleForm.goodsName = selectedGoods.goodsName;
    quickSaleForm.price = selectedGoods.price;
    quickSaleForm.costPrice = selectedGoods.costPrice;
  }
};

// 减少数量
const decreaseQuantity = () => {
  if (quickSaleForm.quantity > 1) {
    quickSaleForm.quantity--;
  }
};

// 增加数量
const increaseQuantity = () => {
  quickSaleForm.quantity++;
};

// 快速销售
const handleQuickSale = async () => {
  if (!quickSaleForm.goodsId) {
    message.warning('请选择商品');
    return;
  }
  
  try {
    const salesData = {
      goodsId: quickSaleForm.goodsId,
      goodsName: quickSaleForm.goodsName,
      price: quickSaleForm.price,
      costPrice: quickSaleForm.costPrice,
      quantity: quickSaleForm.quantity,
      paymentMethod: quickSaleForm.paymentMethod,
    };
    
    const result = await xcSalesApi.createSales(salesData);
    if (result.success) {
      message.success('销售记录创建成功');
      // 重置表单
      quickSaleForm.quantity = 1;
      // 刷新数据
      await initTodaySales();
    } else {
      message.error(result.message || '销售记录创建失败');
    }
  } catch (error) {
    message.error('销售记录创建失败');
    console.error('创建销售记录失败:', error);
  }
};

// 搜索历史记录
const handleSearch = () => {
  paginationConfig.current = 1;
  initHistorySales();
};

// 重置搜索条件
const handleReset = () => {
  Object.keys(queryParam).forEach(key => {
    queryParam[key] = '';
  });
  dateRange.value = [];
  handleSearch();
};

// 表格变化处理
const handleTableChange = (pagination: any) => {
  paginationConfig.current = pagination.current;
  paginationConfig.pageSize = pagination.pageSize;
  initHistorySales();
};

// 选择行处理
const handleSelect = (newSelectedRowKeys: string[], newSelectedRows: XcSales[]) => {
  selectedRowKeys.value = newSelectedRowKeys;
  selectedRows.value = newSelectedRows;
};

// 全选处理
const handleSelectAll = (newSelectedRowKeys: string[], newSelectedRows: XcSales[]) => {
  selectedRowKeys.value = newSelectedRowKeys;
  selectedRows.value = newSelectedRows;
};

// 删除销售记录
const handleDelete = async (id: string) => {
  try {
    const result = await xcSalesApi.delete(id);
    if (result.success) {
      message.success('删除成功');
      // 刷新数据
      await Promise.all([initTodaySales(), initHistorySales()]);
    } else {
      message.error(result.message || '删除失败');
    }
  } catch (error) {
    message.error('删除失败');
    console.error('删除销售记录失败:', error);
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
    const result = await xcSalesApi.batchDelete(ids);
    if (result.success) {
      message.success('批量删除成功');
      selectedRowKeys.value = [];
      selectedRows.value = [];
      await initHistorySales();
    } else {
      message.error(result.message || '批量删除失败');
    }
  } catch (error) {
    message.error('批量删除失败');
    console.error('批量删除销售记录失败:', error);
  }
};

// 组件挂载时初始化数据
onMounted(async () => {
  await Promise.all([initGoodsList(), initTodaySales(), initHistorySales()]);
});
</script>

<style scoped>
.jeecg-demo-layout {
  padding: 24px;
  background: #fff;
  min-height: calc(100vh - 50px);
}

.quick-sale-section {
  background: #f5f5f5;
  padding: 20px;
  border-radius: 8px;
}

.quantity-control {
  display: flex;
  align-items: center;
  width: 200px;
}

.quantity-display {
  flex: 1;
  text-align: center;
  font-size: 16px;
  padding: 0 20px;
}

.payment-methods {
  display: flex;
  flex-wrap: wrap;
}

.table-page-search-wrapper {
  padding: 20px 0;
}

/* 移动端适配 */
@media (max-width: 768px) {
  .jeecg-demo-layout {
    padding: 10px;
  }
  
  .quantity-control {
    width: 100%;
  }
  
  .payment-methods {
    flex-direction: column;
  }
  
  .payment-methods .ant-btn {
    margin-right: 0 !important;
    margin-bottom: 10px;
  }
}
</style>