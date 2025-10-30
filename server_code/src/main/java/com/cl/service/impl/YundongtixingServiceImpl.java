package com.cl.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.cl.utils.PageUtils;
import com.cl.utils.Query;


import com.cl.dao.YundongtixingDao;
import com.cl.entity.YundongtixingEntity;
import com.cl.service.YundongtixingService;
import com.cl.entity.view.YundongtixingView;

@Service("yundongtixingService")
public class YundongtixingServiceImpl extends ServiceImpl<YundongtixingDao, YundongtixingEntity> implements YundongtixingService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<YundongtixingEntity> page = this.selectPage(
                new Query<YundongtixingEntity>(params).getPage(),
                new EntityWrapper<YundongtixingEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<YundongtixingEntity> wrapper) {
		  Page<YundongtixingView> page =new Query<YundongtixingView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<YundongtixingView> selectListView(Wrapper<YundongtixingEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public YundongtixingView selectView(Wrapper<YundongtixingEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
