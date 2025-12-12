// 商品模型
export interface XcGoods {
  id: string;
  goodsName: string;
  price: number;
  costPrice: number;
  description?: string;
  createBy?: string;
  createTime?: string;
  updateBy?: string;
  updateTime?: string;
}

// 销售记录模型
export interface XcSales {
  id: string;
  goodsId: string;
  goodsName: string;
  price: number;
  costPrice: number;
  quantity: number;
  totalAmount: number;
  profit: number;
  paymentMethod: string;
  saleTime?: string;
  createBy?: string;
  createTime?: string;
}

// 日报汇总模型
export interface XcDailySummary {
  id: string;
  summaryDate: string;
  totalSales: number;
  totalProfit: number;
  totalCount: number;
  bestSellingGoods?: string; // 与后端字段保持一致
  createBy?: string;
  createTime?: string;
  updateTime?: string;
}
