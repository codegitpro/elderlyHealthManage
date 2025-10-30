package com.cl.dao;

import com.cl.entity.JiuzhentixingEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.JiuzhentixingView;


/**
 * 就诊提醒
 * 
 * @author 
 * @email 
 * @date 2025-04-07 22:59:49
 */
public interface JiuzhentixingDao extends BaseMapper<JiuzhentixingEntity> {
	
	List<JiuzhentixingView> selectListView(@Param("ew") Wrapper<JiuzhentixingEntity> wrapper);

	List<JiuzhentixingView> selectListView(Pagination page,@Param("ew") Wrapper<JiuzhentixingEntity> wrapper);
	
	JiuzhentixingView selectView(@Param("ew") Wrapper<JiuzhentixingEntity> wrapper);


}
