package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.YiliaojigouxinxiEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.YiliaojigouxinxiView;


/**
 * 医疗机构信息
 *
 * @author 
 * @email 
 * @date 2025-04-07 22:59:49
 */
public interface YiliaojigouxinxiService extends IService<YiliaojigouxinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<YiliaojigouxinxiView> selectListView(Wrapper<YiliaojigouxinxiEntity> wrapper);
   	
   	YiliaojigouxinxiView selectView(@Param("ew") Wrapper<YiliaojigouxinxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<YiliaojigouxinxiEntity> wrapper);
   	
   
}

