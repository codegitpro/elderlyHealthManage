package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.JiuzhentixingEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.JiuzhentixingView;


/**
 * 就诊提醒
 *
 * @author 
 * @email 
 * @date 2025-04-07 22:59:49
 */
public interface JiuzhentixingService extends IService<JiuzhentixingEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<JiuzhentixingView> selectListView(Wrapper<JiuzhentixingEntity> wrapper);
   	
   	JiuzhentixingView selectView(@Param("ew") Wrapper<JiuzhentixingEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<JiuzhentixingEntity> wrapper);
   	
   
}

