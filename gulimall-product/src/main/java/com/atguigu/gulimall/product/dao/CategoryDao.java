package com.atguigu.gulimall.product.dao;

import com.atguigu.gulimall.product.entity.CategoryEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 商品三级分类
 * 
 * @author wmin
 * @email sunlightcs@gmail.com
 * @date 2026-12-21 22:45:14
 */
@Mapper
public interface CategoryDao extends BaseMapper<CategoryEntity> {
	
}
