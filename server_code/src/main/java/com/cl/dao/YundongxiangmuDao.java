package com.cl.dao;

import com.cl.entity.YundongxiangmuEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.YundongxiangmuView;


/**
 * 运动项目
 * 
 * @author 
 * @email 
 * @date 2025-04-07 22:59:50
 */
public interface YundongxiangmuDao extends BaseMapper<YundongxiangmuEntity> {
	
	List<YundongxiangmuView> selectListView(@Param("ew") Wrapper<YundongxiangmuEntity> wrapper);

	List<YundongxiangmuView> selectListView(Pagination page,@Param("ew") Wrapper<YundongxiangmuEntity> wrapper);
	
	YundongxiangmuView selectView(@Param("ew") Wrapper<YundongxiangmuEntity> wrapper);


}
