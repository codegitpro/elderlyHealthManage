package com.cl.dao;

import com.cl.entity.YundongtixingEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.YundongtixingView;


/**
 * 运动提醒
 * 
 * @author 
 * @email 
 * @date 2025-04-07 22:59:50
 */
public interface YundongtixingDao extends BaseMapper<YundongtixingEntity> {
	
	List<YundongtixingView> selectListView(@Param("ew") Wrapper<YundongtixingEntity> wrapper);

	List<YundongtixingView> selectListView(Pagination page,@Param("ew") Wrapper<YundongtixingEntity> wrapper);
	
	YundongtixingView selectView(@Param("ew") Wrapper<YundongtixingEntity> wrapper);


}
