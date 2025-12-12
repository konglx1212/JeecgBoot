<template>
  <a-modal
    :title="title"
    :width="800"
    :visible="visible"
    :confirmLoading="confirmLoading"
    @ok="handleOk"
    @cancel="handleCancel"
    cancelText="关闭">
    <a-spin :spinning="confirmLoading">
      <a-form :form="form">
        <a-row :gutter="24">
          <a-col :span="12">
            <a-form-item label="日期" :labelCol="labelCol" :wrapperCol="wrapperCol">
              <a-date-picker 
                v-decorator="['summaryDate', validatorRules.summaryDate]" 
                placeholder="请选择日期" 
                style="width: 100%"
                format="YYYY-MM-DD"
                :disabled="disableSubmit"
              />
            </a-form-item>
          </a-col>
          <a-col :span="12">
            <a-form-item label="总销售额(元)" :labelCol="labelCol" :wrapperCol="wrapperCol">
              <a-input-number 
                v-decorator="['totalSales', validatorRules.totalSales]" 
                placeholder="请输入总销售额" 
                style="width: 100%" 
                :precision="2" 
                :min="0"
                :disabled="true"
              />
            </a-form-item>
          </a-col>
        </a-row>
        <a-row :gutter="24">
          <a-col :span="12">
            <a-form-item label="总成本(元)" :labelCol="labelCol" :wrapperCol="wrapperCol">
              <a-input-number 
                v-decorator="['totalCost', validatorRules.totalCost]" 
                placeholder="请输入总成本" 
                style="width: 100%" 
                :precision="2" 
                :min="0"
                :disabled="true"
              />
            </a-form-item>
          </a-col>
          <a-col :span="12">
            <a-form-item label="总利润(元)" :labelCol="labelCol" :wrapperCol="wrapperCol">
              <a-input-number 
                v-decorator="['totalProfit', validatorRules.totalProfit]" 
                placeholder="请输入总利润" 
                style="width: 100%" 
                :precision="2" 
                :min="0"
                :disabled="true"
              />
            </a-form-item>
          </a-col>
        </a-row>
        <a-row :gutter="24">
          <a-col :span="12">
            <a-form-item label="交易次数" :labelCol="labelCol" :wrapperCol="wrapperCol">
              <a-input-number 
                v-decorator="['transactionCount', validatorRules.transactionCount]" 
                placeholder="请输入交易次数" 
                style="width: 100%" 
                :min="0"
                :disabled="true"
              />
            </a-form-item>
          </a-col>
          <a-col :span="12">
            <a-form-item label="总数量" :labelCol="labelCol" :wrapperCol="wrapperCol">
              <a-input-number 
                v-decorator="['totalQuantity', validatorRules.totalQuantity]" 
                placeholder="请输入总数量" 
                style="width: 100%" 
                :min="0"
                :disabled="true"
              />
            </a-form-item>
          </a-col>
        </a-row>
        <a-row :gutter="24">
          <a-col :span="12">
            <a-form-item label="现金收入(元)" :labelCol="labelCol" :wrapperCol="wrapperCol">
              <a-input-number 
                v-decorator="['cashAmount', validatorRules.cashAmount]" 
                placeholder="请输入现金收入" 
                style="width: 100%" 
                :precision="2" 
                :min="0"
                :disabled="true"
              />
            </a-form-item>
          </a-col>
          <a-col :span="12">
            <a-form-item label="微信收入(元)" :labelCol="labelCol" :wrapperCol="wrapperCol">
              <a-input-number 
                v-decorator="['wechatAmount', validatorRules.wechatAmount]" 
                placeholder="请输入微信收入" 
                style="width: 100%" 
                :precision="2" 
                :min="0"
                :disabled="true"
              />
            </a-form-item>
          </a-col>
        </a-row>
        <a-row :gutter="24">
          <a-col :span="12">
            <a-form-item label="支付宝收入(元)" :labelCol="labelCol" :wrapperCol="wrapperCol">
              <a-input-number 
                v-decorator="['alipayAmount', validatorRules.alipayAmount]" 
                placeholder="请输入支付宝收入" 
                style="width: 100%" 
                :precision="2" 
                :min="0"
                :disabled="true"
              />
            </a-form-item>
          </a-col>
          <a-col :span="12">
            <a-form-item label="热销商品" :labelCol="labelCol" :wrapperCol="wrapperCol">
              <a-textarea 
                v-decorator="['hotProducts']" 
                placeholder="热销商品" 
                :rows="2" 
                :disabled="true"
              />
            </a-form-item>
          </a-col>
        </a-row>
      </a-form>
    </a-spin>
  </a-modal>
</template>

<script>
import { httpAction } from '@api/manage'
import pick from 'lodash.pick'
import moment from 'moment'

export default {
  name: 'XcDailySummaryModal',
  data() {
    return {
      form: this.$form.createForm(this),
      title: '操作',
      width: 800,
      visible: false,
      model: {},
      labelCol: {
        xs: { span: 24 },
        sm: { span: 5 },
      },
      wrapperCol: {
        xs: { span: 24 },
        sm: { span: 16 },
      },
      confirmLoading: false,
      validatorRules: {
        summaryDate: { rules: [{ required: true, message: '请选择日期!' }] },
        totalSales: { rules: [{ required: true, message: '请输入总销售额!' }] },
        totalCost: { rules: [{ required: true, message: '请输入总成本!' }] },
        totalProfit: { rules: [{ required: true, message: '请输入总利润!' }] },
        transactionCount: { rules: [{ required: true, message: '请输入交易次数!' }] },
        totalQuantity: { rules: [{ required: true, message: '请输入总数量!' }] },
        cashAmount: { rules: [{ required: true, message: '请输入现金收入!' }] },
        wechatAmount: { rules: [{ required: true, message: '请输入微信收入!' }] },
        alipayAmount: { rules: [{ required: true, message: '请输入支付宝收入!' }] },
      },
      url: {
        add: '/xc/xcDailySummary/add',
        edit: '/xc/xcDailySummary/edit',
        generate: '/xc/xcDailySummary/generate'
      },
      disableSubmit: false
    }
  },
  created() {
  },
  methods: {
    add() {
      this.edit({});
    },
    edit(record) {
      this.form.resetFields();
      this.model = Object.assign({}, record);
      this.visible = true;
      this.$nextTick(() => {
        this.form.setFieldsValue(pick(this.model, 'summaryDate', 'totalSales', 'totalCost', 'totalProfit', 'transactionCount', 'totalQuantity', 'cashAmount', 'wechatAmount', 'alipayAmount', 'hotProducts'))
        // 时间格式化
        if (this.model.summaryDate) {
          this.form.setFieldsValue({ summaryDate: moment(this.model.summaryDate, 'YYYY-MM-DD') });
        }
      });
    },
    close() {
      this.$emit('close');
      this.visible = false;
    },
    handleOk() {
      const that = this;
      // 触发表单验证
      this.form.validateFields((err, values) => {
        if (!err) {
          that.confirmLoading = true;
          let httpurl = '';
          let method = '';
          if (!this.model.id) {
            httpurl += this.url.add;
            method = 'post';
          } else {
            httpurl += this.url.edit;
            method = 'put';
          }
          let formData = Object.assign(this.model, values);
          // 时间格式化
          formData.summaryDate = formData.summaryDate ? formData.summaryDate.format('YYYY-MM-DD') : null;
          console.log(formData);
          httpAction(httpurl, formData, method).then((res) => {
            if (res.success) {
              that.$message.success(res.message);
              that.$emit('ok');
            } else {
              that.$message.warning(res.message);
            }
          }).finally(() => {
            that.confirmLoading = false;
            that.close();
          });
        }
      });
    },
    handleCancel() {
      this.close();
    },
    // 生成日报
    generateDailySummary(date) {
      this.form.resetFields();
      this.model = {};
      this.visible = true;
      this.disableSubmit = true;
      this.confirmLoading = true;
      
      // 调用生成日报接口
      httpAction(this.url.generate, { date: date }, 'post').then((res) => {
        if (res.success) {
          this.model = res.result;
          this.$nextTick(() => {
            this.form.setFieldsValue(pick(this.model, 'summaryDate', 'totalSales', 'totalCost', 'totalProfit', 'transactionCount', 'totalQuantity', 'cashAmount', 'wechatAmount', 'alipayAmount', 'hotProducts'))
            if (this.model.summaryDate) {
              this.form.setFieldsValue({ summaryDate: moment(this.model.summaryDate, 'YYYY-MM-DD') });
            }
          });
          this.$message.success('日报生成成功!');
        } else {
          this.$message.warning(res.message);
        }
      }).finally(() => {
        this.confirmLoading = false;
      });
    },
    popupCallback(row) {
      this.form.setFieldsValue(pick(row, 'summaryDate', 'totalSales', 'totalCost', 'totalProfit', 'transactionCount', 'totalQuantity', 'cashAmount', 'wechatAmount', 'alipayAmount', 'hotProducts'))
    },
  }
}
</script>