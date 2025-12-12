<template>
  <div>
    <!-- 查询区域 -->
    <div class="jeecg-basic-table-form-container">
      <a-form ref="formRef" :model="queryParam" :label-col="labelCol" :wrapper-col="wrapperCol">
        <a-row :gutter="24">
          <a-col :lg="8" :md="12" :sm="24">
            <a-form-item label="商品名称">
              <a-input v-model:value="queryParam.goodsName" placeholder="请输入商品名称" />
            </a-form-item>
          </a-col>
          <a-col :lg="8" :md="12" :sm="24">
            <a-form-item label="支付方式">
              <j-dict-select-tag v-model:value="queryParam.paymentMethod" dictCode="payment_method" placeholder="请选择支付方式" />
            </a-form-item>
          </a-col>
          <a-col :lg="8" :md="12" :sm="24">
            <a-form-item label="销售日期">
              <a-date-picker v-model:value="queryParam.saleDate" placeholder="请选择销售日期" style="width: 100%" />
            </a-form-item>
          </a-col>
          <a-col :lg="8" :md="12" :sm="24">
            <span style="float: left; overflow: hidden" class="table-page-search-submitButtons">
              <a-button type="primary" preIcon="search" @click="searchQuery">查询</a-button>
              <a-button type="primary" preIcon="reload" style="margin-left: 8px" @click="searchReset">重置</a-button>
            </span>
          </a-col>
        </a-row>
      </a-form>
    </div>
    <!-- 查询区域-END -->

    <!-- 操作按钮区域 -->
    <div class="table-operator">
      <a-button @click="handleQuickSale" type="primary" icon="plus">快速销售</a-button>
      <a-button @click="handleAdd" type="primary" icon="plus">新增销售记录</a-button>
      <a-button type="primary" icon="download" @click="handleExportXls('销售记录表')">导出</a-button>
      <a-button type="primary" @click="generateDailySummary">生成日报汇总</a-button>
    </div>

    <!-- table区域-begin -->
    <div>
      <a-table
        ref="table"
        size="middle"
        :scroll="{ x: true }"
        bordered
        rowKey="id"
        :columns="columns"
        :dataSource="dataSource"
        :pagination="ipagination"
        :loading="loading"
        class="j-table-force-nowrap"
        @change="handleTableChange"
      >
        <template #bodyCell="{ column, text, record }">
          <template v-if="column.dataIndex === 'totalAmount'">
            <span style="color: #1890ff; font-weight: bold">¥{{ text }}</span>
          </template>
          <template v-if="column.dataIndex === 'profit'">
            <span :style="{ color: text >= 0 ? '#52c41a' : '#ff4d4f', fontWeight: 'bold' }">
              ¥{{ text }}
            </span>
          </template>
          <template v-if="column.dataIndex === 'paymentMethod'">
            <a-tag :color="getPaymentMethodColor(text)">
              {{ text === 'cash' ? '现金' : text === 'wechat' ? '微信' : text === 'alipay' ? '支付宝' : '其他' }}
            </a-tag>
          </template>
          <template v-if="column.dataIndex === 'action'">
            <a @click="handleEdit(record)">编辑</a>
            <a-divider type="vertical" />
            <a-popconfirm title="确定删除吗?" @confirm="() => handleDelete(record.id)">
              <a>删除</a>
            </a-popconfirm>
          </template>
        </template>
      </a-table>
    </div>
    <!-- table区域-end -->

    <!-- 快速销售弹窗 -->
    <xc-quick-sale-modal ref="quickSaleModal" @ok="modalFormOk"></xc-quick-sale-modal>
    <!-- 编辑表单弹窗 -->
    <xc-sales-modal ref="modalForm" @ok="modalFormOk"></xc-sales-modal>
  </div>
</template>

<script>
import { JeecgListMixin } from '@/mixins/JeecgListMixin'
import XcSalesModal from './modules/XcSalesModal'
import XcQuickSaleModal from './modules/XcQuickSaleModal'
import { getAction, postAction } from '@api/manage'
import moment from 'moment'

export default {
  name: 'XcSalesList',
  mixins: [JeecgListMixin],
  components: {
    XcSalesModal,
    XcQuickSaleModal
  },
  data() {
    return {
      description: '销售记录管理页面',
      // 表头
      columns: [
        {
          title: '商品名称',
          align: 'center',
          dataIndex: 'goodsName',
          width: 120
        },
        {
          title: '单价(元)',
          align: 'center',
          dataIndex: 'price',
          width: 80
        },
        {
          title: '数量',
          align: 'center',
          dataIndex: 'quantity',
          width: 60
        },
        {
          title: '销售金额(元)',
          align: 'center',
          dataIndex: 'totalAmount',
          width: 100,
          scopedSlots: { customRender: 'totalAmount' }
        },
        {
          title: '成本金额(元)',
          align: 'center',
          dataIndex: 'totalCost',
          width: 100
        },
        {
          title: '毛利(元)',
          align: 'center',
          dataIndex: 'profit',
          width: 80,
          scopedSlots: { customRender: 'profit' }
        },
        {
          title: '支付方式',
          align: 'center',
          dataIndex: 'paymentMethod',
          width: 80,
          scopedSlots: { customRender: 'paymentMethod' }
        },
        {
          title: '销售时间',
          align: 'center',
          dataIndex: 'saleTime',
          width: 140
        },
        {
          title: '备注',
          align: 'center',
          dataIndex: 'remark',
          width: 120,
          customRender: function(text) {
            return text || '-';
          }
        },
        {
          title: '操作',
          dataIndex: 'action',
          align: 'center',
          fixed: 'right',
          width: 100,
          scopedSlots: { customRender: 'action' }
        }
      ],
      url: {
        list: '/xc/xcSales/list',
        delete: '/xc/xcSales/delete',
        deleteBatch: '/xc/xcSales/deleteBatch',
        exportXlsUrl: '/xc/xcSales/exportXls',
        generateDailySummary: '/xc/xcDailySummary/generate'
      },
      dictOptions: {}
    }
  },
  computed: {
    importExcelUrl: function() {
      return `${window._CONFIG['domianURL']}/${this.url.importExcelUrl}`
    }
  },
  methods: {
    initDictConfig() {},
    
    // 获取支付方式颜色
    getPaymentMethodColor(method) {
      const colors = {
        'cash': 'green',
        'wechat': 'blue',
        'alipay': 'cyan'
      };
      return colors[method] || 'default';
    },
    
    // 快速销售
    handleQuickSale() {
      this.$refs.quickSaleModal.add();
    },
    
    // 生成日报汇总
    generateDailySummary() {
      const that = this;
      this.$confirm({
        title: '生成日报汇总',
        content: '是否生成今天的日报汇总？',
        onOk() {
          const today = moment().format('YYYY-MM-DD');
          postAction(that.url.generateDailySummary, { summaryDate: today }).then((res) => {
            if (res.success) {
              that.$message.success('日报汇总生成成功！');
            } else {
              that.$message.warning(res.message);
            }
          });
        }
      });
    }
  }
}
</script>
<style scoped>
@import '~@assets/less/common.less';

/* 移动端优化样式 */
@media (max-width: 768px) {
  .table-operator {
    display: flex;
    flex-wrap: wrap;
    gap: 8px;
  }
  
  .table-operator .ant-btn {
    margin: 0;
    flex: 1;
    min-width: 120px;
  }
}
</style>