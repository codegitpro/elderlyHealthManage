package com.cl.dao;

import com.cl.entity.YundongjihuaEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.YundongjihuaView;


/**
 * 运动计划
 * 
 * @author 
 * @email 
 * @date 2025-04-07 22:59:50
 */
public interface YundongjihuaDao extends BaseMapper<YundongjihuaEntity> {
	
	List<YundongjihuaView> selectListView(@Param("ew") Wrapper<YundongjihuaEntity> wrapper);

	List<YundongjihuaView> selectListView(Pagination page,@Param("ew") Wrapper<YundongjihuaEntity> wrapper);
	
	YundongjihuaView selectView(@Param("ew") Wrapper<YundongjihuaEntity> wrapper);


}
