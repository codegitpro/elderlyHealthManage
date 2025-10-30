package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.YundongtixingEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.YundongtixingView;


/**
 * 运动提醒
 *
 * @author 
 * @email 
 * @date 2025-04-07 22:59:50
 */
public interface YundongtixingService extends IService<YundongtixingEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<YundongtixingView> selectListView(Wrapper<YundongtixingEntity> wrapper);
   	
   	YundongtixingView selectView(@Param("ew") Wrapper<YundongtixingEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<YundongtixingEntity> wrapper);
   	
   
}

