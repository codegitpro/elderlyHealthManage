package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.YinshijihuaEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.YinshijihuaView;


/**
 * 饮食计划
 *
 * @author 
 * @email 
 * @date 2025-04-07 22:59:50
 */
public interface YinshijihuaService extends IService<YinshijihuaEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<YinshijihuaView> selectListView(Wrapper<YinshijihuaEntity> wrapper);
   	
   	YinshijihuaView selectView(@Param("ew") Wrapper<YinshijihuaEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<YinshijihuaEntity> wrapper);
   	
   
}

