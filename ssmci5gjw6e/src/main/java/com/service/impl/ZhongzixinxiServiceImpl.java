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


import com.dao.ZhongzixinxiDao;
import com.entity.ZhongzixinxiEntity;
import com.service.ZhongzixinxiService;
import com.entity.vo.ZhongzixinxiVO;
import com.entity.view.ZhongzixinxiView;

@Service("zhongzixinxiService")
public class ZhongzixinxiServiceImpl extends ServiceImpl<ZhongzixinxiDao, ZhongzixinxiEntity> implements ZhongzixinxiService {
	

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ZhongzixinxiEntity> page = this.selectPage(
                new Query<ZhongzixinxiEntity>(params).getPage(),
                new EntityWrapper<ZhongzixinxiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ZhongzixinxiEntity> wrapper) {
		  Page<ZhongzixinxiView> page =new Query<ZhongzixinxiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<ZhongzixinxiVO> selectListVO(Wrapper<ZhongzixinxiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public ZhongzixinxiVO selectVO(Wrapper<ZhongzixinxiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<ZhongzixinxiView> selectListView(Wrapper<ZhongzixinxiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ZhongzixinxiView selectView(Wrapper<ZhongzixinxiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
