package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.DiscussyiliaojigouxinxiEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.DiscussyiliaojigouxinxiView;


/**
 * 医疗机构信息评论表
 *
 * @author 
 * @email 
 * @date 2025-04-07 22:59:50
 */
public interface DiscussyiliaojigouxinxiService extends IService<DiscussyiliaojigouxinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscussyiliaojigouxinxiView> selectListView(Wrapper<DiscussyiliaojigouxinxiEntity> wrapper);
   	
   	DiscussyiliaojigouxinxiView selectView(@Param("ew") Wrapper<DiscussyiliaojigouxinxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DiscussyiliaojigouxinxiEntity> wrapper);
   	
   
}

