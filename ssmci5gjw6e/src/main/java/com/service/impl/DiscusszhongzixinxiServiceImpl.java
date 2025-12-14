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


import com.dao.DiscusszhongzixinxiDao;
import com.entity.DiscusszhongzixinxiEntity;
import com.service.DiscusszhongzixinxiService;
import com.entity.vo.DiscusszhongzixinxiVO;
import com.entity.view.DiscusszhongzixinxiView;

@Service("discusszhongzixinxiService")
public class DiscusszhongzixinxiServiceImpl extends ServiceImpl<DiscusszhongzixinxiDao, DiscusszhongzixinxiEntity> implements DiscusszhongzixinxiService {
	

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscusszhongzixinxiEntity> page = this.selectPage(
                new Query<DiscusszhongzixinxiEntity>(params).getPage(),
                new EntityWrapper<DiscusszhongzixinxiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<DiscusszhongzixinxiEntity> wrapper) {
		  Page<DiscusszhongzixinxiView> page =new Query<DiscusszhongzixinxiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<DiscusszhongzixinxiVO> selectListVO(Wrapper<DiscusszhongzixinxiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DiscusszhongzixinxiVO selectVO(Wrapper<DiscusszhongzixinxiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DiscusszhongzixinxiView> selectListView(Wrapper<DiscusszhongzixinxiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiscusszhongzixinxiView selectView(Wrapper<DiscusszhongzixinxiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
