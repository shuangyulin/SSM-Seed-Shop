package com.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import java.lang.*;
import java.math.*;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;

import com.utils.ValidatorUtils;
import com.utils.DeSensUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.annotation.IgnoreAuth;

import com.entity.ZhongzixinxiEntity;
import com.entity.view.ZhongzixinxiView;

import com.service.ZhongzixinxiService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import com.service.StoreupService;
import com.entity.StoreupEntity;

/**
 * 种子信息
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-02 08:04:23
 */
@RestController
@RequestMapping("/zhongzixinxi")
public class ZhongzixinxiController {
    @Autowired
    private ZhongzixinxiService zhongzixinxiService;


    @Autowired
    private StoreupService storeupService;







    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ZhongzixinxiEntity zhongzixinxi,
                @RequestParam(required = false) Double pricestart,
                @RequestParam(required = false) Double priceend,
		HttpServletRequest request){

		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("shangjia")) {
			zhongzixinxi.setShangjiazhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<ZhongzixinxiEntity> ew = new EntityWrapper<ZhongzixinxiEntity>();
        if(pricestart!=null) ew.ge("price", pricestart);
        if(priceend!=null) ew.le("price", priceend);


        //查询结果
		PageUtils page = zhongzixinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zhongzixinxi), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }

    /**
     * 前台列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,ZhongzixinxiEntity zhongzixinxi,
                @RequestParam(required = false) Double pricestart,
                @RequestParam(required = false) Double priceend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<ZhongzixinxiEntity> ew = new EntityWrapper<ZhongzixinxiEntity>();
        if(pricestart!=null) ew.ge("price", pricestart);
        if(priceend!=null) ew.le("price", priceend);

        //查询结果
		PageUtils page = zhongzixinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zhongzixinxi), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }


	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ZhongzixinxiEntity zhongzixinxi){
       	EntityWrapper<ZhongzixinxiEntity> ew = new EntityWrapper<ZhongzixinxiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( zhongzixinxi, "zhongzixinxi"));
        return R.ok().put("data", zhongzixinxiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ZhongzixinxiEntity zhongzixinxi){
        EntityWrapper< ZhongzixinxiEntity> ew = new EntityWrapper< ZhongzixinxiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( zhongzixinxi, "zhongzixinxi"));
		ZhongzixinxiView zhongzixinxiView =  zhongzixinxiService.selectView(ew);
		return R.ok("查询种子信息成功").put("data", zhongzixinxiView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ZhongzixinxiEntity zhongzixinxi = zhongzixinxiService.selectById(id);
        if(null==zhongzixinxi.getClicknum()){
            zhongzixinxi.setClicknum(0);
        }
		zhongzixinxi.setClicknum(zhongzixinxi.getClicknum()+1);
		zhongzixinxi.setClicktime(new Date());
		zhongzixinxiService.updateById(zhongzixinxi);
        zhongzixinxi = zhongzixinxiService.selectView(new EntityWrapper<ZhongzixinxiEntity>().eq("id", id));
				Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(zhongzixinxi,deSens);
        return R.ok().put("data", zhongzixinxi);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ZhongzixinxiEntity zhongzixinxi = zhongzixinxiService.selectById(id);
        if(null==zhongzixinxi.getClicknum()){
            zhongzixinxi.setClicknum(0);
        }
		zhongzixinxi.setClicknum(zhongzixinxi.getClicknum()+1);
		zhongzixinxi.setClicktime(new Date());
		zhongzixinxiService.updateById(zhongzixinxi);
        zhongzixinxi = zhongzixinxiService.selectView(new EntityWrapper<ZhongzixinxiEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(zhongzixinxi,deSens);
        return R.ok().put("data", zhongzixinxi);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody ZhongzixinxiEntity zhongzixinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zhongzixinxi);

        zhongzixinxiService.insert(zhongzixinxi);
        return R.ok().put("data",zhongzixinxi.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody ZhongzixinxiEntity zhongzixinxi, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(zhongzixinxi);

        zhongzixinxiService.insert(zhongzixinxi);
        return R.ok().put("data",zhongzixinxi.getId());
    }




    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody ZhongzixinxiEntity zhongzixinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zhongzixinxi);
        //全部更新
        zhongzixinxiService.updateById(zhongzixinxi);
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<ZhongzixinxiEntity> list = new ArrayList<ZhongzixinxiEntity>();
        for(Long id : ids) {
            ZhongzixinxiEntity zhongzixinxi = zhongzixinxiService.selectById(id);
            zhongzixinxi.setSfsh(sfsh);
            zhongzixinxi.setShhf(shhf);
            list.add(zhongzixinxi);
        }
        zhongzixinxiService.updateBatchById(list);
        return R.ok();
    }



    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        zhongzixinxiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }

	/**
     * 前台智能排序
     */
	@IgnoreAuth
    @RequestMapping("/autoSort")
    public R autoSort(@RequestParam Map<String, Object> params,ZhongzixinxiEntity zhongzixinxi, HttpServletRequest request,String pre){
        EntityWrapper<ZhongzixinxiEntity> ew = new EntityWrapper<ZhongzixinxiEntity>();
        ew.eq("onshelves","1");
        Map<String, Object> newMap = new HashMap<String, Object>();
        Map<String, Object> param = new HashMap<String, Object>();
        // 组装参数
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
		params.put("sort", "clicknum");

        params.put("order", "desc");
		PageUtils page = zhongzixinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zhongzixinxi), params), params));
        return R.ok().put("data", page);
    }









}
