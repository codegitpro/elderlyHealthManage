package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.YundongjihuaEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.YundongjihuaView;


/**
 * 运动计划
 *
 * @author 
 * @email 
 * @date 2025-04-07 22:59:50
 */
public interface YundongjihuaService extends IService<YundongjihuaEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<YundongjihuaView> selectListView(Wrapper<YundongjihuaEntity> wrapper);
   	
   	YundongjihuaView selectView(@Param("ew") Wrapper<YundongjihuaEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<YundongjihuaEntity> wrapper);
   	
   
}

