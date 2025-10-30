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


import com.cl.dao.DiscussyundongxiangmuDao;
import com.cl.entity.DiscussyundongxiangmuEntity;
import com.cl.service.DiscussyundongxiangmuService;
import com.cl.entity.view.DiscussyundongxiangmuView;

@Service("discussyundongxiangmuService")
public class DiscussyundongxiangmuServiceImpl extends ServiceImpl<DiscussyundongxiangmuDao, DiscussyundongxiangmuEntity> implements DiscussyundongxiangmuService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscussyundongxiangmuEntity> page = this.selectPage(
                new Query<DiscussyundongxiangmuEntity>(params).getPage(),
                new EntityWrapper<DiscussyundongxiangmuEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<DiscussyundongxiangmuEntity> wrapper) {
		  Page<DiscussyundongxiangmuView> page =new Query<DiscussyundongxiangmuView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<DiscussyundongxiangmuView> selectListView(Wrapper<DiscussyundongxiangmuEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiscussyundongxiangmuView selectView(Wrapper<DiscussyundongxiangmuEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
