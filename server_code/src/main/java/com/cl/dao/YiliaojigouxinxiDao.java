package com.cl.dao;

import com.cl.entity.YiliaojigouxinxiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.YiliaojigouxinxiView;


/**
 * 医疗机构信息
 * 
 * @author 
 * @email 
 * @date 2025-04-07 22:59:49
 */
public interface YiliaojigouxinxiDao extends BaseMapper<YiliaojigouxinxiEntity> {
	
	List<YiliaojigouxinxiView> selectListView(@Param("ew") Wrapper<YiliaojigouxinxiEntity> wrapper);

	List<YiliaojigouxinxiView> selectListView(Pagination page,@Param("ew") Wrapper<YiliaojigouxinxiEntity> wrapper);
	
	YiliaojigouxinxiView selectView(@Param("ew") Wrapper<YiliaojigouxinxiEntity> wrapper);


}
