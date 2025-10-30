package com.cl.dao;

import com.cl.entity.DiscussjiankangzixunEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.DiscussjiankangzixunView;


/**
 * 健康资讯评论表
 * 
 * @author 
 * @email 
 * @date 2025-04-07 22:59:50
 */
public interface DiscussjiankangzixunDao extends BaseMapper<DiscussjiankangzixunEntity> {
	
	List<DiscussjiankangzixunView> selectListView(@Param("ew") Wrapper<DiscussjiankangzixunEntity> wrapper);

	List<DiscussjiankangzixunView> selectListView(Pagination page,@Param("ew") Wrapper<DiscussjiankangzixunEntity> wrapper);
	
	DiscussjiankangzixunView selectView(@Param("ew") Wrapper<DiscussjiankangzixunEntity> wrapper);


}
