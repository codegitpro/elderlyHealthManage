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

import com.cl.entity.YuyuejiluEntity;
import com.cl.entity.view.YuyuejiluView;

import com.cl.service.YuyuejiluService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

/**
 * 预约记录
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-07 22:59:49
 */
@RestController
@RequestMapping("/yuyuejilu")
public class YuyuejiluController {
    @Autowired
    private YuyuejiluService yuyuejiluService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,YuyuejiluEntity yuyuejilu,
                                                                                                                                                                    HttpServletRequest request){
                    String tableName = request.getSession().getAttribute("tableName").toString();
                                                                                                                                                                                        if(tableName.equals("yonghu")) {
                    yuyuejilu.setYonghuming((String)request.getSession().getAttribute("username"));
                                    }
                                                                                                                                                                                                            EntityWrapper<YuyuejiluEntity> ew = new EntityWrapper<YuyuejiluEntity>();
                                                                                                                                                                                                                                                                
        
        
        PageUtils page = yuyuejiluService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yuyuejilu), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,YuyuejiluEntity yuyuejilu,
		HttpServletRequest request){
        EntityWrapper<YuyuejiluEntity> ew = new EntityWrapper<YuyuejiluEntity>();

		PageUtils page = yuyuejiluService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yuyuejilu), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( YuyuejiluEntity yuyuejilu){
       	EntityWrapper<YuyuejiluEntity> ew = new EntityWrapper<YuyuejiluEntity>();
      	ew.allEq(MPUtil.allEQMapPre( yuyuejilu, "yuyuejilu")); 
        return R.ok().put("data", yuyuejiluService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(YuyuejiluEntity yuyuejilu){
        EntityWrapper< YuyuejiluEntity> ew = new EntityWrapper< YuyuejiluEntity>();
 		ew.allEq(MPUtil.allEQMapPre( yuyuejilu, "yuyuejilu")); 
		YuyuejiluView yuyuejiluView =  yuyuejiluService.selectView(ew);
		return R.ok("查询预约记录成功").put("data", yuyuejiluView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        YuyuejiluEntity yuyuejilu = yuyuejiluService.selectById(id);
		yuyuejilu = yuyuejiluService.selectView(new EntityWrapper<YuyuejiluEntity>().eq("id", id));
        return R.ok().put("data", yuyuejilu);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        YuyuejiluEntity yuyuejilu = yuyuejiluService.selectById(id);
		yuyuejilu = yuyuejiluService.selectView(new EntityWrapper<YuyuejiluEntity>().eq("id", id));
        return R.ok().put("data", yuyuejilu);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    @SysLog("新增预约记录")
    public R save(@RequestBody YuyuejiluEntity yuyuejilu, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(yuyuejilu);
        yuyuejiluService.insert(yuyuejilu);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @SysLog("新增预约记录")
    @RequestMapping("/add")
    public R add(@RequestBody YuyuejiluEntity yuyuejilu, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(yuyuejilu);
        yuyuejiluService.insert(yuyuejilu);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改预约记录")
    public R update(@RequestBody YuyuejiluEntity yuyuejilu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(yuyuejilu);
        yuyuejiluService.updateById(yuyuejilu);//全部更新
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    @SysLog("审核预约记录")
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<YuyuejiluEntity> list = new ArrayList<YuyuejiluEntity>();
        for(Long id : ids) {
            YuyuejiluEntity yuyuejilu = yuyuejiluService.selectById(id);
            yuyuejilu.setSfsh(sfsh);
            yuyuejilu.setShhf(shhf);
            list.add(yuyuejilu);
        }
        yuyuejiluService.updateBatchById(list);
        return R.ok();
    }


    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除预约记录")
    public R delete(@RequestBody Long[] ids){
        yuyuejiluService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	









}
