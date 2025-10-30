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


import com.cl.dao.DiscussyiliaojigouxinxiDao;
import com.cl.entity.DiscussyiliaojigouxinxiEntity;
import com.cl.service.DiscussyiliaojigouxinxiService;
import com.cl.entity.view.DiscussyiliaojigouxinxiView;

@Service("discussyiliaojigouxinxiService")
public class DiscussyiliaojigouxinxiServiceImpl extends ServiceImpl<DiscussyiliaojigouxinxiDao, DiscussyiliaojigouxinxiEntity> implements DiscussyiliaojigouxinxiService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscussyiliaojigouxinxiEntity> page = this.selectPage(
                new Query<DiscussyiliaojigouxinxiEntity>(params).getPage(),
                new EntityWrapper<DiscussyiliaojigouxinxiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<DiscussyiliaojigouxinxiEntity> wrapper) {
		  Page<DiscussyiliaojigouxinxiView> page =new Query<DiscussyiliaojigouxinxiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<DiscussyiliaojigouxinxiView> selectListView(Wrapper<DiscussyiliaojigouxinxiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiscussyiliaojigouxinxiView selectView(Wrapper<DiscussyiliaojigouxinxiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
