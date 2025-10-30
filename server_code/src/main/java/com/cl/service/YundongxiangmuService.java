package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.YundongxiangmuEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.YundongxiangmuView;


/**
 * 运动项目
 *
 * @author 
 * @email 
 * @date 2025-04-07 22:59:50
 */
public interface YundongxiangmuService extends IService<YundongxiangmuEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<YundongxiangmuView> selectListView(Wrapper<YundongxiangmuEntity> wrapper);
   	
   	YundongxiangmuView selectView(@Param("ew") Wrapper<YundongxiangmuEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<YundongxiangmuEntity> wrapper);
   	
   
}

