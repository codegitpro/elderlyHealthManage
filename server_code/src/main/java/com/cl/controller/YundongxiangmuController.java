package com.cl.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;

import com.cl.utils.ValidatorUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.cl.annotation.IgnoreAuth;
import com.cl.annotation.SysLog;

import com.cl.entity.YundongxiangmuEntity;
import com.cl.entity.view.YundongxiangmuView;

import com.cl.service.YundongxiangmuService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;
import com.cl.service.StoreupService;
import com.cl.entity.StoreupEntity;

/**
 * 运动项目
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-07 22:59:50
 */
@RestController
@RequestMapping("/yundongxiangmu")
public class YundongxiangmuController {
    @Autowired
    private YundongxiangmuService yundongxiangmuService;

    @Autowired
    private StoreupService storeupService;








    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,YundongxiangmuEntity yundongxiangmu,
                                                                                                                                                        HttpServletRequest request){
                                    EntityWrapper<YundongxiangmuEntity> ew = new EntityWrapper<YundongxiangmuEntity>();
                                                                                                                                                                                                                                            
        
        
        PageUtils page = yundongxiangmuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yundongxiangmu), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,YundongxiangmuEntity yundongxiangmu,
		HttpServletRequest request){
        EntityWrapper<YundongxiangmuEntity> ew = new EntityWrapper<YundongxiangmuEntity>();

		PageUtils page = yundongxiangmuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yundongxiangmu), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( YundongxiangmuEntity yundongxiangmu){
       	EntityWrapper<YundongxiangmuEntity> ew = new EntityWrapper<YundongxiangmuEntity>();
      	ew.allEq(MPUtil.allEQMapPre( yundongxiangmu, "yundongxiangmu")); 
        return R.ok().put("data", yundongxiangmuService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(YundongxiangmuEntity yundongxiangmu){
        EntityWrapper< YundongxiangmuEntity> ew = new EntityWrapper< YundongxiangmuEntity>();
 		ew.allEq(MPUtil.allEQMapPre( yundongxiangmu, "yundongxiangmu")); 
		YundongxiangmuView yundongxiangmuView =  yundongxiangmuService.selectView(ew);
		return R.ok("查询运动项目成功").put("data", yundongxiangmuView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        YundongxiangmuEntity yundongxiangmu = yundongxiangmuService.selectById(id);
		yundongxiangmu.setClicktime(new Date());
		yundongxiangmuService.updateById(yundongxiangmu);
		yundongxiangmu = yundongxiangmuService.selectView(new EntityWrapper<YundongxiangmuEntity>().eq("id", id));
        return R.ok().put("data", yundongxiangmu);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        YundongxiangmuEntity yundongxiangmu = yundongxiangmuService.selectById(id);
		yundongxiangmu.setClicktime(new Date());
		yundongxiangmuService.updateById(yundongxiangmu);
		yundongxiangmu = yundongxiangmuService.selectView(new EntityWrapper<YundongxiangmuEntity>().eq("id", id));
        return R.ok().put("data", yundongxiangmu);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    @SysLog("新增运动项目")
    public R save(@RequestBody YundongxiangmuEntity yundongxiangmu, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(yundongxiangmu);
        yundongxiangmuService.insert(yundongxiangmu);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @SysLog("新增运动项目")
    @RequestMapping("/add")
    public R add(@RequestBody YundongxiangmuEntity yundongxiangmu, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(yundongxiangmu);
        yundongxiangmuService.insert(yundongxiangmu);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改运动项目")
    public R update(@RequestBody YundongxiangmuEntity yundongxiangmu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(yundongxiangmu);
        yundongxiangmuService.updateById(yundongxiangmu);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除运动项目")
    public R delete(@RequestBody Long[] ids){
        yundongxiangmuService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	
	/**
     * 前端智能排序
     */
	@IgnoreAuth
    @RequestMapping("/autoSort")
    public R autoSort(@RequestParam Map<String, Object> params,YundongxiangmuEntity yundongxiangmu, HttpServletRequest request,String pre){
        EntityWrapper<YundongxiangmuEntity> ew = new EntityWrapper<YundongxiangmuEntity>();
        Map<String, Object> newMap = new HashMap<String, Object>();
        Map<String, Object> param = new HashMap<String, Object>();
		Iterator<Map.Entry<String, Object>> it = param.entrySet().iterator();
		while (it.hasNext()) {
			Map.Entry<String, Object> entry = it.next();
			String key = entry.getKey();
			String newKey = entry.getKey();
			if (pre.endsWith(".")) {
				newMap.put(pre + newKey, entry.getValue());
			} else if (StringUtils.isEmpty(pre)) {
				newMap.put(newKey, entry.getValue());
			} else {
				newMap.put(pre + "." + newKey, entry.getValue());
			}
		}
		params.put("sort", "clicktime");
        params.put("order", "desc");
		PageUtils page = yundongxiangmuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yundongxiangmu), params), params));
        return R.ok().put("data", page);
    }









}
