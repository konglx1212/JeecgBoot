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
            <a-form-item label="商品" :labelCol="labelCol" :wrapperCol="wrapperCol">
              <j-search-select-tag
                v-decorator="['goodsId', validatorRules.goodsId]"
                :dictOptions="goodsOptions"
                :async="true"
                placeholder="请选择商品"
                @change="handleGoodsChange"
              />
            </a-form-item>
          </a-col>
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
        </a-row>
        <a-row :gutter="24">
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
          <a-col :span="12">
            <a-form-item label="销售金额(元)" :labelCol="labelCol" :wrapperCol="wrapperCol">
              <a-input-number 
                v-decorator="['totalAmount', validatorRules.totalAmount]" 
                placeholder="销售金额" 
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
            <a-form-item label="支付方式" :labelCol="labelCol" :wrapperCol="wrapperCol">
              <j-dict-select-tag 
                v-decorator="['paymentMethod', validatorRules.paymentMethod]" 
                :triggerChange="true" 
                placeholder="请选择支付方式" 
                dictCode="payment_method"
              />
            </a-form-item>
          </a-col>
          <a-col :span="12">
            <a-form-item label="成本价(元)" :labelCol="labelCol" :wrapperCol="wrapperCol">
              <a-input-number 
                v-decorator="['costPrice']" 
                placeholder="成本价" 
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
            <a-form-item label="备注" :labelCol="{ span: 3 }" :wrapperCol="{ span: 20 }">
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
  name: 'XcSalesModal',
  components: {
    JDictSelectTag,
    JSearchSelectTag
  },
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
        goodsId: { rules: [{ required: true, message: '请选择商品!' }] },
        price: { rules: [{ required: true, message: '请输入单价!' }] },
        quantity: { rules: [{ required: true, message: '请输入数量!' }] },
        totalAmount: { rules: [{ required: true, message: '请输入销售金额!' }] },
        paymentMethod: { rules: [{ required: true, message: '请选择支付方式!' }] },
      },
      url: {
        add: '/xc/xcSales/add',
        edit: '/xc/xcSales/edit',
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
        this.form.setFieldsValue(pick(this.model, 'goodsId', 'price', 'quantity', 'totalAmount', 'costPrice', 'paymentMethod', 'remark'))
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
          // 设置商品名称
          if (formData.goodsId && this.goodsMap[formData.goodsId]) {
            formData.goodsName = this.goodsMap[formData.goodsId].goodsName;
          }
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
          costPrice: goods.costPrice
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
      this.form.setFieldsValue(pick(row, 'goodsId', 'price', 'quantity', 'totalAmount', 'costPrice', 'paymentMethod', 'remark'))
    },
  }
}
</script>