import { defHttp } from '/@/utils/http/axios';
import { XcGoods, XcSales, XcDailySummary } from './model/xiaochiModel';

enum Api {
  XcGoods = '/xiaochi/xcGoods',
  XcSales = '/xiaochi/xcSales',
  XcDailySummary = '/xiaochi/xcDailySummary',
}

// 商品管理相关接口
export const xcGoodsApi = {
  // 获取列表
  getList: (params: any) => defHttp.get<XcGoods[]>({
    url: `${Api.XcGoods}/list`,
    params,
  }),
  // 添加商品
  add: (params: XcGoods) => defHttp.post<XcGoods>({
    url: `${Api.XcGoods}/add`,
    params,
  }),
  // 编辑商品
  edit: (params: XcGoods) => defHttp.put<XcGoods>({
    url: `${Api.XcGoods}/edit`,
    params,
  }),
  // 删除商品
  delete: (id: string) => defHttp.delete({
    url: `${Api.XcGoods}/delete`,
    params: { id },
  }),
  // 批量删除
  batchDelete: (ids: string) => defHttp.delete({
    url: `${Api.XcGoods}/deleteBatch`,
    params: { ids },
  }),
  // 获取所有商品（用于下拉选择）
  getAllGoods: () => defHttp.get<XcGoods[]>({
    url: `${Api.XcGoods}/getAllGoods`,
  }),
};

// 销售记录相关接口
export const xcSalesApi = {
  // 获取列表
  getList: (params: any) => defHttp.get<XcSales[]>({
    url: `${Api.XcSales}/list`,
    params,
  }),
  // 创建销售记录
  createSales: (params: XcSales) => defHttp.post<XcSales>({
    url: `${Api.XcSales}/createSales`,
    params,
  }),
  // 删除销售记录
  delete: (id: string) => defHttp.delete({
    url: `${Api.XcSales}/delete`,
    params: { id },
  }),
  // 批量删除
  batchDelete: (ids: string) => defHttp.delete({
    url: `${Api.XcSales}/deleteBatch`,
    params: { ids },
  }),
  // 生成日报汇总
  generateSummary: (date: string) => defHttp.get({
    url: `${Api.XcSales}/generateSummary`,
    params: { date },
  }),
  // 查询今日销售记录
  todaySales: () => defHttp.get<XcSales[]>({
    url: `${Api.XcSales}/todaySales`,
  }),
};

// 日报汇总相关接口
export const xcDailySummaryApi = {
  // 获取列表
  getList: (params: any) => defHttp.get<XcDailySummary[]>({
    url: `${Api.XcDailySummary}/list`,
    params,
  }),
  // 删除汇总记录
  delete: (id: string) => defHttp.delete({
    url: `${Api.XcDailySummary}/delete`,
    params: { id },
  }),
  // 批量删除
  batchDelete: (ids: string) => defHttp.delete({
    url: `${Api.XcDailySummary}/deleteBatch`,
    params: { ids },
  }),
  // 根据日期查询
  getByDate: (date: string) => defHttp.get<XcDailySummary>({
    url: `${Api.XcDailySummary}/getByDate`,
    params: { date },
  }),
  // 重新生成汇总
  regenerateSummary: (date: string) => defHttp.get({
    url: `${Api.XcDailySummary}/regenerateSummary`,
    params: { date },
  }),
};
