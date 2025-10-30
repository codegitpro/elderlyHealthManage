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

import com.cl.entity.JiuzhentixingEntity;
import com.cl.entity.view.JiuzhentixingView;

import com.cl.service.JiuzhentixingService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

/**
 * 就诊提醒
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-07 22:59:49
 */
@RestController
@RequestMapping("/jiuzhentixing")
public class JiuzhentixingController {
    @Autowired
    private JiuzhentixingService jiuzhentixingService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,JiuzhentixingEntity jiuzhentixing,
                                                                                                                                            HttpServletRequest request){
                    String tableName = request.getSession().getAttribute("tableName").toString();
                                                                                                                                                                                        if(tableName.equals("yonghu")) {
                    jiuzhentixing.setYonghuming((String)request.getSession().getAttribute("username"));
                                    }
                                                                                                                                                    EntityWrapper<JiuzhentixingEntity> ew = new EntityWrapper<JiuzhentixingEntity>();
                                                                                                                                                                                                                        
        
        
        PageUtils page = jiuzhentixingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, jiuzhentixing), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,JiuzhentixingEntity jiuzhentixing,
		HttpServletRequest request){
        EntityWrapper<JiuzhentixingEntity> ew = new EntityWrapper<JiuzhentixingEntity>();

		PageUtils page = jiuzhentixingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, jiuzhentixing), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( JiuzhentixingEntity jiuzhentixing){
       	EntityWrapper<JiuzhentixingEntity> ew = new EntityWrapper<JiuzhentixingEntity>();
      	ew.allEq(MPUtil.allEQMapPre( jiuzhentixing, "jiuzhentixing")); 
        return R.ok().put("data", jiuzhentixingService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(JiuzhentixingEntity jiuzhentixing){
        EntityWrapper< JiuzhentixingEntity> ew = new EntityWrapper< JiuzhentixingEntity>();
 		ew.allEq(MPUtil.allEQMapPre( jiuzhentixing, "jiuzhentixing")); 
		JiuzhentixingView jiuzhentixingView =  jiuzhentixingService.selectView(ew);
		return R.ok("查询就诊提醒成功").put("data", jiuzhentixingView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        JiuzhentixingEntity jiuzhentixing = jiuzhentixingService.selectById(id);
		jiuzhentixing = jiuzhentixingService.selectView(new EntityWrapper<JiuzhentixingEntity>().eq("id", id));
        return R.ok().put("data", jiuzhentixing);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        JiuzhentixingEntity jiuzhentixing = jiuzhentixingService.selectById(id);
		jiuzhentixing = jiuzhentixingService.selectView(new EntityWrapper<JiuzhentixingEntity>().eq("id", id));
        return R.ok().put("data", jiuzhentixing);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    @SysLog("新增就诊提醒")
    public R save(@RequestBody JiuzhentixingEntity jiuzhentixing, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(jiuzhentixing);
        jiuzhentixingService.insert(jiuzhentixing);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @SysLog("新增就诊提醒")
    @RequestMapping("/add")
    public R add(@RequestBody JiuzhentixingEntity jiuzhentixing, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(jiuzhentixing);
        jiuzhentixingService.insert(jiuzhentixing);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改就诊提醒")
    public R update(@RequestBody JiuzhentixingEntity jiuzhentixing, HttpServletRequest request){
        //ValidatorUtils.validateEntity(jiuzhentixing);
        jiuzhentixingService.updateById(jiuzhentixing);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除就诊提醒")
    public R delete(@RequestBody Long[] ids){
        jiuzhentixingService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	









}
