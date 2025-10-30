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

import com.cl.entity.YinshijihuaEntity;
import com.cl.entity.view.YinshijihuaView;

import com.cl.service.YinshijihuaService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

/**
 * 饮食计划
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-07 22:59:50
 */
@RestController
@RequestMapping("/yinshijihua")
public class YinshijihuaController {
    @Autowired
    private YinshijihuaService yinshijihuaService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,YinshijihuaEntity yinshijihua,
                                                                                                                                                                                    HttpServletRequest request){
                    String tableName = request.getSession().getAttribute("tableName").toString();
                                                                                                                                                                                                                    if(tableName.equals("yonghu")) {
                    yinshijihua.setYonghuming((String)request.getSession().getAttribute("username"));
                                    }
                                                                                                                        EntityWrapper<YinshijihuaEntity> ew = new EntityWrapper<YinshijihuaEntity>();
                                                                                                                                                                                                                                                                                
        
        
        PageUtils page = yinshijihuaService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yinshijihua), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,YinshijihuaEntity yinshijihua,
		HttpServletRequest request){
        EntityWrapper<YinshijihuaEntity> ew = new EntityWrapper<YinshijihuaEntity>();

		PageUtils page = yinshijihuaService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yinshijihua), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( YinshijihuaEntity yinshijihua){
       	EntityWrapper<YinshijihuaEntity> ew = new EntityWrapper<YinshijihuaEntity>();
      	ew.allEq(MPUtil.allEQMapPre( yinshijihua, "yinshijihua")); 
        return R.ok().put("data", yinshijihuaService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(YinshijihuaEntity yinshijihua){
        EntityWrapper< YinshijihuaEntity> ew = new EntityWrapper< YinshijihuaEntity>();
 		ew.allEq(MPUtil.allEQMapPre( yinshijihua, "yinshijihua")); 
		YinshijihuaView yinshijihuaView =  yinshijihuaService.selectView(ew);
		return R.ok("查询饮食计划成功").put("data", yinshijihuaView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        YinshijihuaEntity yinshijihua = yinshijihuaService.selectById(id);
		yinshijihua = yinshijihuaService.selectView(new EntityWrapper<YinshijihuaEntity>().eq("id", id));
        return R.ok().put("data", yinshijihua);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        YinshijihuaEntity yinshijihua = yinshijihuaService.selectById(id);
		yinshijihua = yinshijihuaService.selectView(new EntityWrapper<YinshijihuaEntity>().eq("id", id));
        return R.ok().put("data", yinshijihua);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    @SysLog("新增饮食计划")
    public R save(@RequestBody YinshijihuaEntity yinshijihua, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(yinshijihua);
        yinshijihuaService.insert(yinshijihua);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @SysLog("新增饮食计划")
    @RequestMapping("/add")
    public R add(@RequestBody YinshijihuaEntity yinshijihua, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(yinshijihua);
        yinshijihuaService.insert(yinshijihua);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改饮食计划")
    public R update(@RequestBody YinshijihuaEntity yinshijihua, HttpServletRequest request){
        //ValidatorUtils.validateEntity(yinshijihua);
        yinshijihuaService.updateById(yinshijihua);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除饮食计划")
    public R delete(@RequestBody Long[] ids){
        yinshijihuaService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	









}
