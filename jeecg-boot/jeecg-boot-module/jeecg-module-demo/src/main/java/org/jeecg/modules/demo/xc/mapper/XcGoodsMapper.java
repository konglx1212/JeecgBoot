package org.jeecg.modules.demo.xc.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Param;
import org.jeecg.modules.demo.xc.entity.XcGoods;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * @Description: 商品表
 * @Author: jeecg-boot
 * @Date: 2025-01-01
 * @Version: V1.0
 */
public interface XcGoodsMapper extends BaseMapper<XcGoods> {

	/**
	 * 获取启用的商品列表
	 * @return
	 */
	List<XcGoods> selectActiveGoods();
}