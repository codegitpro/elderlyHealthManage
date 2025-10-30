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

import com.cl.entity.YundongtixingEntity;
import com.cl.entity.view.YundongtixingView;

import com.cl.service.YundongtixingService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

/**
 * 运动提醒
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-07 22:59:50
 */
@RestController
@RequestMapping("/yundongtixing")
public class YundongtixingController {
    @Autowired
    private YundongtixingService yundongtixingService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,YundongtixingEntity yundongtixing,
                                                                                                                                            HttpServletRequest request){
                    String tableName = request.getSession().getAttribute("tableName").toString();
                                                                                                                                                                                                                    if(tableName.equals("yonghu")) {
                    yundongtixing.setYonghuming((String)request.getSession().getAttribute("username"));
                                    }
                                                                                                                        EntityWrapper<YundongtixingEntity> ew = new EntityWrapper<YundongtixingEntity>();
                                                                                                                                                                                                                        
        
        
        PageUtils page = yundongtixingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yundongtixing), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,YundongtixingEntity yundongtixing,
		HttpServletRequest request){
        EntityWrapper<YundongtixingEntity> ew = new EntityWrapper<YundongtixingEntity>();

		PageUtils page = yundongtixingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yundongtixing), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( YundongtixingEntity yundongtixing){
       	EntityWrapper<YundongtixingEntity> ew = new EntityWrapper<YundongtixingEntity>();
      	ew.allEq(MPUtil.allEQMapPre( yundongtixing, "yundongtixing")); 
        return R.ok().put("data", yundongtixingService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(YundongtixingEntity yundongtixing){
        EntityWrapper< YundongtixingEntity> ew = new EntityWrapper< YundongtixingEntity>();
 		ew.allEq(MPUtil.allEQMapPre( yundongtixing, "yundongtixing")); 
		YundongtixingView yundongtixingView =  yundongtixingService.selectView(ew);
		return R.ok("查询运动提醒成功").put("data", yundongtixingView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        YundongtixingEntity yundongtixing = yundongtixingService.selectById(id);
		yundongtixing = yundongtixingService.selectView(new EntityWrapper<YundongtixingEntity>().eq("id", id));
        return R.ok().put("data", yundongtixing);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        YundongtixingEntity yundongtixing = yundongtixingService.selectById(id);
		yundongtixing = yundongtixingService.selectView(new EntityWrapper<YundongtixingEntity>().eq("id", id));
        return R.ok().put("data", yundongtixing);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    @SysLog("新增运动提醒")
    public R save(@RequestBody YundongtixingEntity yundongtixing, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(yundongtixing);
        yundongtixingService.insert(yundongtixing);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @SysLog("新增运动提醒")
    @RequestMapping("/add")
    public R add(@RequestBody YundongtixingEntity yundongtixing, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(yundongtixing);
        yundongtixingService.insert(yundongtixing);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改运动提醒")
    public R update(@RequestBody YundongtixingEntity yundongtixing, HttpServletRequest request){
        //ValidatorUtils.validateEntity(yundongtixing);
        yundongtixingService.updateById(yundongtixing);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除运动提醒")
    public R delete(@RequestBody Long[] ids){
        yundongtixingService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	









}
