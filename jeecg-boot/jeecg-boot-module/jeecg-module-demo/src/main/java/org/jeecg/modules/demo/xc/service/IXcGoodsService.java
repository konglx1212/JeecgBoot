package org.jeecg.modules.demo.xc.service;

import org.jeecg.common.system.base.service.JeecgService;
import org.jeecg.modules.demo.xc.entity.XcGoods;

import java.util.List;

/**
 * @Description: 商品表
 * @Author: jeecg-boot
 * @Date: 2025-01-01
 * @Version: V1.0
 */
public interface IXcGoodsService extends JeecgService<XcGoods> {

	/**
	 * 获取启用的商品列表
	 * @return
	 */
	List<XcGoods> getActiveGoods();
}