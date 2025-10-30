package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.JiankangzixunEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.JiankangzixunView;


/**
 * 健康资讯
 *
 * @author 
 * @email 
 * @date 2025-04-07 22:59:49
 */
public interface JiankangzixunService extends IService<JiankangzixunEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<JiankangzixunView> selectListView(Wrapper<JiankangzixunEntity> wrapper);
   	
   	JiankangzixunView selectView(@Param("ew") Wrapper<JiankangzixunEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<JiankangzixunEntity> wrapper);
   	
   
}

