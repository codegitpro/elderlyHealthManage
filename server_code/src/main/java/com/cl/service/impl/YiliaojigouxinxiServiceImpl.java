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


import com.cl.dao.YiliaojigouxinxiDao;
import com.cl.entity.YiliaojigouxinxiEntity;
import com.cl.service.YiliaojigouxinxiService;
import com.cl.entity.view.YiliaojigouxinxiView;

@Service("yiliaojigouxinxiService")
public class YiliaojigouxinxiServiceImpl extends ServiceImpl<YiliaojigouxinxiDao, YiliaojigouxinxiEntity> implements YiliaojigouxinxiService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<YiliaojigouxinxiEntity> page = this.selectPage(
                new Query<YiliaojigouxinxiEntity>(params).getPage(),
                new EntityWrapper<YiliaojigouxinxiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<YiliaojigouxinxiEntity> wrapper) {
		  Page<YiliaojigouxinxiView> page =new Query<YiliaojigouxinxiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<YiliaojigouxinxiView> selectListView(Wrapper<YiliaojigouxinxiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public YiliaojigouxinxiView selectView(Wrapper<YiliaojigouxinxiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
