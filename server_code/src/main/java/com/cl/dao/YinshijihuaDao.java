package com.cl.dao;

import com.cl.entity.YinshijihuaEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.YinshijihuaView;


/**
 * 饮食计划
 * 
 * @author 
 * @email 
 * @date 2025-04-07 22:59:50
 */
public interface YinshijihuaDao extends BaseMapper<YinshijihuaEntity> {
	
	List<YinshijihuaView> selectListView(@Param("ew") Wrapper<YinshijihuaEntity> wrapper);

	List<YinshijihuaView> selectListView(Pagination page,@Param("ew") Wrapper<YinshijihuaEntity> wrapper);
	
	YinshijihuaView selectView(@Param("ew") Wrapper<YinshijihuaEntity> wrapper);


}
