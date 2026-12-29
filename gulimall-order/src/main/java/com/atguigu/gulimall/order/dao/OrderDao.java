package com.atguigu.gulimall.order.dao;

import com.atguigu.gulimall.order.entity.OrderEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 订单
 * 
 * @author wmin
 * @email sunlightcs@gmail.com
 * @date 2026-12-23 16:16:51
 */
@Mapper
public interface OrderDao extends BaseMapper<OrderEntity> {
	
}
