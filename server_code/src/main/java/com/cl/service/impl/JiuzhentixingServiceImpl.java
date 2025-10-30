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


import com.cl.dao.JiuzhentixingDao;
import com.cl.entity.JiuzhentixingEntity;
import com.cl.service.JiuzhentixingService;
import com.cl.entity.view.JiuzhentixingView;

@Service("jiuzhentixingService")
public class JiuzhentixingServiceImpl extends ServiceImpl<JiuzhentixingDao, JiuzhentixingEntity> implements JiuzhentixingService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<JiuzhentixingEntity> page = this.selectPage(
                new Query<JiuzhentixingEntity>(params).getPage(),
                new EntityWrapper<JiuzhentixingEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<JiuzhentixingEntity> wrapper) {
		  Page<JiuzhentixingView> page =new Query<JiuzhentixingView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<JiuzhentixingView> selectListView(Wrapper<JiuzhentixingEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public JiuzhentixingView selectView(Wrapper<JiuzhentixingEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
