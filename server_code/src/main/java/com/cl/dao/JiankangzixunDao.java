package com.cl.dao;

import com.cl.entity.JiankangzixunEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.JiankangzixunView;


/**
 * 健康资讯
 * 
 * @author 
 * @email 
 * @date 2025-04-07 22:59:49
 */
public interface JiankangzixunDao extends BaseMapper<JiankangzixunEntity> {
	
	List<JiankangzixunView> selectListView(@Param("ew") Wrapper<JiankangzixunEntity> wrapper);

	List<JiankangzixunView> selectListView(Pagination page,@Param("ew") Wrapper<JiankangzixunEntity> wrapper);
	
	JiankangzixunView selectView(@Param("ew") Wrapper<JiankangzixunEntity> wrapper);


}
