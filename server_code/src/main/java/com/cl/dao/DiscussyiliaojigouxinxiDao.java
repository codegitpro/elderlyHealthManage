package com.cl.dao;

import com.cl.entity.DiscussyiliaojigouxinxiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.DiscussyiliaojigouxinxiView;


/**
 * 医疗机构信息评论表
 * 
 * @author 
 * @email 
 * @date 2025-04-07 22:59:50
 */
public interface DiscussyiliaojigouxinxiDao extends BaseMapper<DiscussyiliaojigouxinxiEntity> {
	
	List<DiscussyiliaojigouxinxiView> selectListView(@Param("ew") Wrapper<DiscussyiliaojigouxinxiEntity> wrapper);

	List<DiscussyiliaojigouxinxiView> selectListView(Pagination page,@Param("ew") Wrapper<DiscussyiliaojigouxinxiEntity> wrapper);
	
	DiscussyiliaojigouxinxiView selectView(@Param("ew") Wrapper<DiscussyiliaojigouxinxiEntity> wrapper);


}
