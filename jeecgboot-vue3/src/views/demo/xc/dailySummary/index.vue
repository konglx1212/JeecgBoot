<template>
  <div>
    <!-- 查询区域 -->
    <xc-daily-summary-search-form ref="searchForm" @search="searchQuery" @reset="searchReset"></xc-daily-summary-search-form>
    
    <!-- 操作按钮区域 -->
    <div class="table-operator">
      <a-button @click="handleAdd" type="primary" icon="plus">新增</a-button>
      <a-button @click="handleGenerate" type="primary" icon="bar-chart">生成日报</a-button>
      <a-button @click="handleExportXls('日报汇总')" type="primary" icon="download">导出</a-button>
      <a-upload name="file" :showUploadList="false" :multiple="false" :headers="tokenHeader" :action="importExcelUrl" @change="handleImportExcel">
        <a-button type="primary" icon="import">导入</a-button>
      </a-upload>
      <a-dropdown v-if="selectedRowKeys.length > 0">
        <a-menu slot="overlay">
          <a-menu-item key="1" @click="batchDel">
            <a-icon type="delete"/>删除
          </a-menu-item>
        </a-menu>
        <a-button style="margin-left: 8px"> 批量操作 
          <a-icon type="down" />
        </a-button>
      </a-dropdown>
    </div>

    <!-- table区域-begin -->
    <div>
      <div class="ant-alert ant-alert-info" style="margin-bottom: 16px;">
        <i class="anticon anticon-info-circle ant-alert-icon"></i> 已选择 <a style="font-weight: 600">{{ selectedRowKeys.length }}</a>项
        <a style="margin-left: 24px" @click="onClearSelected">清空</a>
      </div>

      <a-table
        ref="table"
        size="middle"
        bordered
        rowKey="id"
        :columns="columns"
        :dataSource="dataSource"
        :pagination="ipagination"
        :loading="loading"
        :rowSelection="{selectedRowKeys: selectedRowKeys, onChange: onSelectChange}"
        class="j-table-force-nowrap"
        @change="handleTableChange">

        <span slot="action" slot-scope="text, record">
          <a @click="handleEdit(record)">编辑</a>
          <a-divider type="vertical" />
          <a-dropdown>
            <a class="ant-dropdown-link">更多 <a-icon type="down" /></a>
            <a-menu slot="overlay">
              <a-menu-item>
                <a @click="handleDetail(record)">详情</a>
              </a-menu-item>
              <a-menu-item>
                <a-popconfirm title="确定删除吗?" @confirm="() => handleDelete(record.id)">
                  <a>删除</a>
                </a-popconfirm>
              </a-menu-item>
            </a-menu>
          </a-dropdown>
        </span>

      </a-table>
    </div>
    <!-- table区域-end -->

    <!-- 表单区域 -->
    <xc-daily-summary-modal ref="modalForm" @ok="modalFormOk"></xc-daily-summary-modal>
  </div>
</template>

<script>
import '@/assets/less/TableExpand.less'
import { mixinDevice } from '@/utils/mixin'
import { JeecgListMixin } from '@/mixins/JeecgListMixin'
import XcDailySummaryModal from './modules/XcDailySummaryModal'
import XcDailySummarySearchForm from './modules/XcDailySummarySearchForm'

export default {
  name: 'XcDailySummaryList',
  mixins: [JeecgListMixin, mixinDevice],
  components: {
    XcDailySummaryModal,
    XcDailySummarySearchForm
  },
  data() {
    return {
      description: '日报汇总管理页面',
      // 表头
      columns: [
        {
          title: '#',
          dataIndex: '',
          key: 'rowIndex',
          width: 60,
          align: 'center',
          customRender: function(t, r, index) {
            return parseInt(index) + 1;
          }
        },
        {
          title: '日期',
          align: 'center',
          dataIndex: 'summaryDate',
          customRender: function(text) {
            return !text ? '' : (text.length > 10 ? text.substr(0, 10) : text);
          }
        },
        {
          title: '总销售额',
          align: 'center',
          dataIndex: 'totalSales'
        },
        {
          title: '总成本',
          align: 'center',
          dataIndex: 'totalCost'
        },
        {
          title: '总利润',
          align: 'center',
          dataIndex: 'totalProfit'
        },
        {
          title: '交易次数',
          align: 'center',
          dataIndex: 'transactionCount'
        },
        {
          title: '总数量',
          align: 'center',
          dataIndex: 'totalQuantity'
        },
        {
          title: '现金收入',
          align: 'center',
          dataIndex: 'cashAmount'
        },
        {
          title: '微信收入',
          align: 'center',
          dataIndex: 'wechatAmount'
        },
        {
          title: '支付宝收入',
          align: 'center',
          dataIndex: 'alipayAmount'
        },
        {
          title: '热销商品',
          align: 'center',
          dataIndex: 'hotProducts',
          customRender: function(text) {
            return !text ? '' : (text.length > 50 ? text.substr(0, 50) + '...' : text);
          }
        },
        {
          title: '操作',
          dataIndex: 'action',
          align: 'center',
          fixed: 'right',
          width: 147,
          scopedSlots: { customRender: 'action' }
        }
      ],
      url: {
        list: '/xc/xcDailySummary/list',
        delete: '/xc/xcDailySummary/delete',
        deleteBatch: '/xc/xcDailySummary/deleteBatch',
        exportXlsUrl: '/xc/xcDailySummary/exportXls',
        importExcelUrl: '/xc/xcDailySummary/importExcel',
        generate: '/xc/xcDailySummary/generate'
      },
      dictOptions: {},
      superFieldList: [],
    }
  },
  created() {
    this.getSuperFieldList();
  },
  computed: {
    importExcelUrl: function() {
      return `${window._CONFIG['domianURL']}/${this.url.importExcelUrl}`;
    }
  },
  methods: {
    initDictConfig() {},
    getSuperFieldList() {
      let fieldList = [];
      fieldList.push({ type: 'date', value: 'summaryDate', text: '日期' });
      fieldList.push({ type: 'BigDecimal', value: 'totalSales', text: '总销售额', dictCode: '' });
      fieldList.push({ type: 'BigDecimal', value: 'totalCost', text: '总成本', dictCode: '' });
      fieldList.push({ type: 'BigDecimal', value: 'totalProfit', text: '总利润', dictCode: '' });
      fieldList.push({ type: 'int', value: 'transactionCount', text: '交易次数', dictCode: '' });
      fieldList.push({ type: 'int', value: 'totalQuantity', text: '总数量', dictCode: '' });
      fieldList.push({ type: 'BigDecimal', value: 'cashAmount', text: '现金收入', dictCode: '' });
      fieldList.push({ type: 'BigDecimal', value: 'wechatAmount', text: '微信收入', dictCode: '' });
      fieldList.push({ type: 'BigDecimal', value: 'alipayAmount', text: '支付宝收入', dictCode: '' });
      fieldList.push({ type: 'string', value: 'hotProducts', text: '热销商品', dictCode: '' });
      this.superFieldList = fieldList;
    },
    // 生成日报
    handleGenerate() {
      this.$message.info('请选择要生成日报的日期');
      this.$refs.searchForm.queryParam = {};
      this.$refs.searchForm.queryParam.dateRange = [];
      
      // 显示日期选择对话框
      this.$confirm({
        title: '生成日报',
        content: '请选择要生成日报的日期',
        okText: '选择日期',
        cancelText: '取消',
        onOk: () => {
          this.showDatePicker();
        }
      });
    },
    // 显示日期选择器
    showDatePicker() {
      const that = this;
      this.$modal.confirm({
        title: '选择日期',
        content: h => (
          <a-date-picker
            style="width: 100%"
            placeholder="请选择日期"
            format="YYYY-MM-DD"
            onChange={(date) => that.selectedDate = date}
          />
        ),
        onOk: () => {
          if (that.selectedDate) {
            that.generateDailySummary(that.selectedDate.format('YYYY-MM-DD'));
          } else {
            that.$message.warning('请选择日期');
          }
        }
      });
    },
    // 生成日报汇总
    generateDailySummary(date) {
      this.$refs.modalForm.generateDailySummary(date);
    },
    // 查询
    searchQuery(queryParam) {
      this.queryParam = queryParam;
      this.loadData(1);
    },
    // 重置
    searchReset() {
      this.queryParam = {};
      this.loadData(1);
    }
  }
}
</script>
<style scoped>
@import '~@assets/less/common.less';
</style>