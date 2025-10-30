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

import com.cl.entity.DiscussyundongxiangmuEntity;
import com.cl.entity.view.DiscussyundongxiangmuView;

import com.cl.service.DiscussyundongxiangmuService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

/**
 * 运动项目评论表
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-07 22:59:50
 */
@RestController
@RequestMapping("/discussyundongxiangmu")
public class DiscussyundongxiangmuController {
    @Autowired
    private DiscussyundongxiangmuService discussyundongxiangmuService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,DiscussyundongxiangmuEntity discussyundongxiangmu,
                                                                                                                            HttpServletRequest request){
                                    EntityWrapper<DiscussyundongxiangmuEntity> ew = new EntityWrapper<DiscussyundongxiangmuEntity>();
                                                                                                                                                                                        
        
        
        PageUtils page = discussyundongxiangmuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discussyundongxiangmu), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,DiscussyundongxiangmuEntity discussyundongxiangmu,
		HttpServletRequest request){
        EntityWrapper<DiscussyundongxiangmuEntity> ew = new EntityWrapper<DiscussyundongxiangmuEntity>();

		PageUtils page = discussyundongxiangmuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discussyundongxiangmu), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( DiscussyundongxiangmuEntity discussyundongxiangmu){
       	EntityWrapper<DiscussyundongxiangmuEntity> ew = new EntityWrapper<DiscussyundongxiangmuEntity>();
      	ew.allEq(MPUtil.allEQMapPre( discussyundongxiangmu, "discussyundongxiangmu")); 
        return R.ok().put("data", discussyundongxiangmuService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(DiscussyundongxiangmuEntity discussyundongxiangmu){
        EntityWrapper< DiscussyundongxiangmuEntity> ew = new EntityWrapper< DiscussyundongxiangmuEntity>();
 		ew.allEq(MPUtil.allEQMapPre( discussyundongxiangmu, "discussyundongxiangmu")); 
		DiscussyundongxiangmuView discussyundongxiangmuView =  discussyundongxiangmuService.selectView(ew);
		return R.ok("查询运动项目评论表成功").put("data", discussyundongxiangmuView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        DiscussyundongxiangmuEntity discussyundongxiangmu = discussyundongxiangmuService.selectById(id);
		discussyundongxiangmu = discussyundongxiangmuService.selectView(new EntityWrapper<DiscussyundongxiangmuEntity>().eq("id", id));
        return R.ok().put("data", discussyundongxiangmu);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        DiscussyundongxiangmuEntity discussyundongxiangmu = discussyundongxiangmuService.selectById(id);
		discussyundongxiangmu = discussyundongxiangmuService.selectView(new EntityWrapper<DiscussyundongxiangmuEntity>().eq("id", id));
        return R.ok().put("data", discussyundongxiangmu);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    @SysLog("新增运动项目评论表")
    public R save(@RequestBody DiscussyundongxiangmuEntity discussyundongxiangmu, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(discussyundongxiangmu);
        discussyundongxiangmuService.insert(discussyundongxiangmu);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @SysLog("新增运动项目评论表")
    @RequestMapping("/add")
    public R add(@RequestBody DiscussyundongxiangmuEntity discussyundongxiangmu, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(discussyundongxiangmu);
        discussyundongxiangmuService.insert(discussyundongxiangmu);
        return R.ok();
    }

     /**
     * 获取用户密保
     */
    @RequestMapping("/security")
    @IgnoreAuth
    public R security(@RequestParam String username){
        DiscussyundongxiangmuEntity discussyundongxiangmu = discussyundongxiangmuService.selectOne(new EntityWrapper<DiscussyundongxiangmuEntity>().eq("", username));
        return R.ok().put("data", discussyundongxiangmu);
    }


    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @IgnoreAuth
    public R update(@RequestBody DiscussyundongxiangmuEntity discussyundongxiangmu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(discussyundongxiangmu);
        discussyundongxiangmuService.updateById(discussyundongxiangmu);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除运动项目评论表")
    public R delete(@RequestBody Long[] ids){
        discussyundongxiangmuService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	
	/**
     * 前端智能排序
     */
	@IgnoreAuth
    @RequestMapping("/autoSort")
    public R autoSort(@RequestParam Map<String, Object> params,DiscussyundongxiangmuEntity discussyundongxiangmu, HttpServletRequest request,String pre){
        EntityWrapper<DiscussyundongxiangmuEntity> ew = new EntityWrapper<DiscussyundongxiangmuEntity>();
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
		PageUtils page = discussyundongxiangmuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discussyundongxiangmu), params), params));
        return R.ok().put("data", page);
    }









}
