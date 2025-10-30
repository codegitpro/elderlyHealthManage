package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.DiscussjiankangzixunEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.DiscussjiankangzixunView;


/**
 * 健康资讯评论表
 *
 * @author 
 * @email 
 * @date 2025-04-07 22:59:50
 */
public interface DiscussjiankangzixunService extends IService<DiscussjiankangzixunEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscussjiankangzixunView> selectListView(Wrapper<DiscussjiankangzixunEntity> wrapper);
   	
   	DiscussjiankangzixunView selectView(@Param("ew") Wrapper<DiscussjiankangzixunEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DiscussjiankangzixunEntity> wrapper);
   	
   
}

