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

import com.cl.entity.YundongjihuaEntity;
import com.cl.entity.view.YundongjihuaView;

import com.cl.service.YundongjihuaService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

/**
 * 运动计划
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-07 22:59:50
 */
@RestController
@RequestMapping("/yundongjihua")
public class YundongjihuaController {
    @Autowired
    private YundongjihuaService yundongjihuaService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,YundongjihuaEntity yundongjihua,
                                                                                                                                                        HttpServletRequest request){
                    String tableName = request.getSession().getAttribute("tableName").toString();
                                                                                                                                                                                                                                                if(tableName.equals("yonghu")) {
                    yundongjihua.setYonghuming((String)request.getSession().getAttribute("username"));
                                    }
                                                                                                                        EntityWrapper<YundongjihuaEntity> ew = new EntityWrapper<YundongjihuaEntity>();
                                                                                                                                                                                                                                            
        
        
        PageUtils page = yundongjihuaService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yundongjihua), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,YundongjihuaEntity yundongjihua,
		HttpServletRequest request){
        EntityWrapper<YundongjihuaEntity> ew = new EntityWrapper<YundongjihuaEntity>();

		PageUtils page = yundongjihuaService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yundongjihua), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( YundongjihuaEntity yundongjihua){
       	EntityWrapper<YundongjihuaEntity> ew = new EntityWrapper<YundongjihuaEntity>();
      	ew.allEq(MPUtil.allEQMapPre( yundongjihua, "yundongjihua")); 
        return R.ok().put("data", yundongjihuaService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(YundongjihuaEntity yundongjihua){
        EntityWrapper< YundongjihuaEntity> ew = new EntityWrapper< YundongjihuaEntity>();
 		ew.allEq(MPUtil.allEQMapPre( yundongjihua, "yundongjihua")); 
		YundongjihuaView yundongjihuaView =  yundongjihuaService.selectView(ew);
		return R.ok("查询运动计划成功").put("data", yundongjihuaView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        YundongjihuaEntity yundongjihua = yundongjihuaService.selectById(id);
		yundongjihua = yundongjihuaService.selectView(new EntityWrapper<YundongjihuaEntity>().eq("id", id));
        return R.ok().put("data", yundongjihua);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        YundongjihuaEntity yundongjihua = yundongjihuaService.selectById(id);
		yundongjihua = yundongjihuaService.selectView(new EntityWrapper<YundongjihuaEntity>().eq("id", id));
        return R.ok().put("data", yundongjihua);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    @SysLog("新增运动计划")
    public R save(@RequestBody YundongjihuaEntity yundongjihua, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(yundongjihua);
        yundongjihuaService.insert(yundongjihua);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @SysLog("新增运动计划")
    @RequestMapping("/add")
    public R add(@RequestBody YundongjihuaEntity yundongjihua, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(yundongjihua);
        yundongjihuaService.insert(yundongjihua);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改运动计划")
    public R update(@RequestBody YundongjihuaEntity yundongjihua, HttpServletRequest request){
        //ValidatorUtils.validateEntity(yundongjihua);
        yundongjihuaService.updateById(yundongjihua);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除运动计划")
    public R delete(@RequestBody Long[] ids){
        yundongjihuaService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	









}
