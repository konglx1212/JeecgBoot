package org.jeecg.modules.demo.xc.service.impl;

import org.jeecg.modules.demo.xc.entity.XcGoods;
import org.jeecg.modules.demo.xc.mapper.XcGoodsMapper;
import org.jeecg.modules.demo.xc.service.IXcGoodsService;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;

/**
 * @Description: 商品表
 * @Author: jeecg-boot
 * @Date: 2025-01-01
 * @Version: V1.0
 */
@Service
public class XcGoodsServiceImpl extends ServiceImpl<XcGoodsMapper, XcGoods> implements IXcGoodsService {

	@Override
	public List<XcGoods> getActiveGoods() {
		return baseMapper.selectActiveGoods();
	}
}