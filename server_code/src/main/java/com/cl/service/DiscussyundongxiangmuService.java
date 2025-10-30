package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.DiscussyundongxiangmuEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.DiscussyundongxiangmuView;


/**
 * 运动项目评论表
 *
 * @author 
 * @email 
 * @date 2025-04-07 22:59:50
 */
public interface DiscussyundongxiangmuService extends IService<DiscussyundongxiangmuEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscussyundongxiangmuView> selectListView(Wrapper<DiscussyundongxiangmuEntity> wrapper);
   	
   	DiscussyundongxiangmuView selectView(@Param("ew") Wrapper<DiscussyundongxiangmuEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DiscussyundongxiangmuEntity> wrapper);
   	
   
}

