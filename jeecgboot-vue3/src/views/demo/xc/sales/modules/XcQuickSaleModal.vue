<template>
  <a-modal
    :title="title"
    :width="600"
    :visible="visible"
    :confirmLoading="confirmLoading"
    @ok="handleOk"
    @cancel="handleCancel"
    cancelText="关闭">
    <a-spin :spinning="confirmLoading">
      <a-form :form="form">
        <a-row :gutter="24">
          <a-col :span="24">
            <a-form-item label="商品" :labelCol="{ span: 4 }" :wrapperCol="{ span: 20 }">
              <j-search-select-tag
                v-decorator="['goodsId', validatorRules.goodsId]"
                :dictOptions="goodsOptions"
                :async="true"
                placeholder="请选择商品"
                @change="handleGoodsChange"
              />
            </a-form-item>
          </a-col>
        </a-row>
        <a-row :gutter="24">
          <a-col :span="12">
            <a-form-item label="单价(元)" :labelCol="labelCol" :wrapperCol="wrapperCol">
              <a-input-number 
                v-decorator="['price', validatorRules.price]" 
                placeholder="请输入单价" 
                style="width: 100%" 
                :precision="2" 
                :min="0"
                :disabled="true"
              />
            </a-form-item>
          </a-col>
          <a-col :span="12">
            <a-form-item label="数量" :labelCol="labelCol" :wrapperCol="wrapperCol">
              <a-input-number 
                v-decorator="['quantity', validatorRules.quantity]" 
                placeholder="请输入数量" 
                style="width: 100%" 
                :min="1"
                @change="calculateAmount"
              />
            </a-form-item>
          </a-col>
        </a-row>
        <a-row :gutter="24">
          <a-col :span="24">
            <a-form-item label="总金额(元)" :labelCol="{ span: 4 }" :wrapperCol="{ span: 20 }">
              <a-input-number 
                v-decorator="['totalAmount', validatorRules.totalAmount]" 
                placeholder="总金额" 
                style="width: 100%" 
                :precision="2" 
                :min="0"
                :disabled="true"
              />
            </a-form-item>
          </a-col>
        </a-row>
        <a-row :gutter="24">
          <a-col :span="24">
            <a-form-item label="支付方式" :labelCol="{ span: 4 }" :wrapperCol="{ span: 20 }">
              <j-dict-select-tag 
                v-decorator="['paymentMethod', validatorRules.paymentMethod]" 
                :triggerChange="true" 
                placeholder="请选择支付方式" 
                dictCode="payment_method"
              />
            </a-form-item>
          </a-col>
        </a-row>
        <a-row :gutter="24">
          <a-col :span="24">
            <a-form-item label="备注" :labelCol="{ span: 4 }" :wrapperCol="{ span: 20 }">
              <a-textarea v-decorator="['remark']" placeholder="请输入备注" :rows="2" />
            </a-form-item>
          </a-col>
        </a-row>
      </a-form>
    </a-spin>
  </a-modal>
</template>

<script>
import { httpAction, getAction } from '@api/manage'
import pick from 'lodash.pick'
import JDictSelectTag from '@comp/dict/JDictSelectTag'
import JSearchSelectTag from '@comp/dict/JSearchSelectTag'

export default {
  name: 'XcQuickSaleModal',
  components: {
    JDictSelectTag,
    JSearchSelectTag
  },
  data() {
    return {
      form: this.$form.createForm(this),
      title: '快速销售',
      width: 600,
      visible: false,
      model: {},
      labelCol: {
        xs: { span: 24 },
        sm: { span: 7 },
      },
      wrapperCol: {
        xs: { span: 24 },
        sm: { span: 17 },
      },
      confirmLoading: false,
      validatorRules: {
        goodsId: { rules: [{ required: true, message: '请选择商品!' }] },
        price: { rules: [{ required: true, message: '请输入单价!' }] },
        quantity: { rules: [{ required: true, message: '请输入数量!' }] },
        totalAmount: { rules: [{ required: true, message: '请输入总金额!' }] },
        paymentMethod: { rules: [{ required: true, message: '请选择支付方式!' }] },
      },
      url: {
        add: '/xc/xcSales/add',
        getActiveGoods: '/xc/xcGoods/activeGoods'
      },
      goodsOptions: [],
      goodsMap: {}
    }
  },
  created() {
    this.loadActiveGoods();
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
        this.form.setFieldsValue(pick(this.model, 'goodsId', 'price', 'quantity', 'totalAmount', 'paymentMethod', 'remark'))
        if (record.goodsId) {
          this.handleGoodsChange(record.goodsId);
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
          let formData = Object.assign(this.model, values);
          // 设置商品名称
          if (formData.goodsId && this.goodsMap[formData.goodsId]) {
            formData.goodsName = this.goodsMap[formData.goodsId].goodsName;
          }
          console.log(formData);
          httpAction(this.url.add, formData, 'post').then((res) => {
            if (res.success) {
              that.$message.success('销售成功!');
              that.$emit('ok');
              // 快速销售成功后自动清空表单，便于继续录入
              that.form.resetFields();
              that.model = {};
            } else {
              that.$message.warning(res.message);
            }
          }).finally(() => {
            that.confirmLoading = false;
          });
        }
      });
    },
    handleCancel() {
      this.close();
    },
    // 加载启用的商品
    loadActiveGoods() {
      getAction(this.url.getActiveGoods).then((res) => {
        if (res.success) {
          this.goodsOptions = res.result.map(item => ({
            value: item.id,
            text: item.goodsName,
            title: `${item.goodsName} - ¥${item.price}`
          }));
          // 构建商品映射
          res.result.forEach(item => {
            this.goodsMap[item.id] = item;
          });
        }
      });
    },
    // 商品选择变化
    handleGoodsChange(goodsId) {
      if (goodsId && this.goodsMap[goodsId]) {
        const goods = this.goodsMap[goodsId];
        this.form.setFieldsValue({
          price: goods.price,
          quantity: 1
        });
        this.calculateAmount();
      }
    },
    // 计算销售金额
    calculateAmount() {
      const price = this.form.getFieldValue('price') || 0;
      const quantity = this.form.getFieldValue('quantity') || 0;
      const totalAmount = (price * quantity).toFixed(2);
      this.form.setFieldsValue({
        totalAmount: parseFloat(totalAmount)
      });
    },
    popupCallback(row) {
      this.form.setFieldsValue(pick(row, 'goodsId', 'price', 'quantity', 'totalAmount', 'paymentMethod', 'remark'))
    },
  }
}
</script>