package com.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.utils.PageUtils;
import com.utils.Query;


import com.dao.ZhongzileixingDao;
import com.entity.ZhongzileixingEntity;
import com.service.ZhongzileixingService;
import com.entity.vo.ZhongzileixingVO;
import com.entity.view.ZhongzileixingView;

@Service("zhongzileixingService")
public class ZhongzileixingServiceImpl extends ServiceImpl<ZhongzileixingDao, ZhongzileixingEntity> implements ZhongzileixingService {
	

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ZhongzileixingEntity> page = this.selectPage(
                new Query<ZhongzileixingEntity>(params).getPage(),
                new EntityWrapper<ZhongzileixingEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ZhongzileixingEntity> wrapper) {
		  Page<ZhongzileixingView> page =new Query<ZhongzileixingView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<ZhongzileixingVO> selectListVO(Wrapper<ZhongzileixingEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public ZhongzileixingVO selectVO(Wrapper<ZhongzileixingEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<ZhongzileixingView> selectListView(Wrapper<ZhongzileixingEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ZhongzileixingView selectView(Wrapper<ZhongzileixingEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
