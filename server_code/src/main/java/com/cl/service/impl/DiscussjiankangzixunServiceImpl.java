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


import com.cl.dao.DiscussjiankangzixunDao;
import com.cl.entity.DiscussjiankangzixunEntity;
import com.cl.service.DiscussjiankangzixunService;
import com.cl.entity.view.DiscussjiankangzixunView;

@Service("discussjiankangzixunService")
public class DiscussjiankangzixunServiceImpl extends ServiceImpl<DiscussjiankangzixunDao, DiscussjiankangzixunEntity> implements DiscussjiankangzixunService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscussjiankangzixunEntity> page = this.selectPage(
                new Query<DiscussjiankangzixunEntity>(params).getPage(),
                new EntityWrapper<DiscussjiankangzixunEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<DiscussjiankangzixunEntity> wrapper) {
		  Page<DiscussjiankangzixunView> page =new Query<DiscussjiankangzixunView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<DiscussjiankangzixunView> selectListView(Wrapper<DiscussjiankangzixunEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiscussjiankangzixunView selectView(Wrapper<DiscussjiankangzixunEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
