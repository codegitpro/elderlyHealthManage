package com.cl.dao;

import com.cl.entity.DiscussyundongxiangmuEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.DiscussyundongxiangmuView;


/**
 * 运动项目评论表
 * 
 * @author 
 * @email 
 * @date 2025-04-07 22:59:50
 */
public interface DiscussyundongxiangmuDao extends BaseMapper<DiscussyundongxiangmuEntity> {
	
	List<DiscussyundongxiangmuView> selectListView(@Param("ew") Wrapper<DiscussyundongxiangmuEntity> wrapper);

	List<DiscussyundongxiangmuView> selectListView(Pagination page,@Param("ew") Wrapper<DiscussyundongxiangmuEntity> wrapper);
	
	DiscussyundongxiangmuView selectView(@Param("ew") Wrapper<DiscussyundongxiangmuEntity> wrapper);


}
