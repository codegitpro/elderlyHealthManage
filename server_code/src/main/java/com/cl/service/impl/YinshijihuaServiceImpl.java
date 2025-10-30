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


import com.cl.dao.YinshijihuaDao;
import com.cl.entity.YinshijihuaEntity;
import com.cl.service.YinshijihuaService;
import com.cl.entity.view.YinshijihuaView;

@Service("yinshijihuaService")
public class YinshijihuaServiceImpl extends ServiceImpl<YinshijihuaDao, YinshijihuaEntity> implements YinshijihuaService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<YinshijihuaEntity> page = this.selectPage(
                new Query<YinshijihuaEntity>(params).getPage(),
                new EntityWrapper<YinshijihuaEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<YinshijihuaEntity> wrapper) {
		  Page<YinshijihuaView> page =new Query<YinshijihuaView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<YinshijihuaView> selectListView(Wrapper<YinshijihuaEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public YinshijihuaView selectView(Wrapper<YinshijihuaEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
