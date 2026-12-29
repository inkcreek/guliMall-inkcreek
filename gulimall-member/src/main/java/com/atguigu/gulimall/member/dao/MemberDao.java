package com.atguigu.gulimall.member.dao;

import com.atguigu.gulimall.member.entity.MemberEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 会员
 * 
 * @author wmin
 * @email sunlightcs@gmail.com
 * @date 2026-12-23 15:49:00
 */
@Mapper
public interface MemberDao extends BaseMapper<MemberEntity> {
	
}
