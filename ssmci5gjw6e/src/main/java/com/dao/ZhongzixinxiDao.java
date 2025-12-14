package com.dao;

import com.entity.ZhongzixinxiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.ZhongzixinxiVO;
import com.entity.view.ZhongzixinxiView;


/**
 * 种子信息
 * 
 * @author 
 * @email 
 * @date 2025-04-02 08:04:23
 */
public interface ZhongzixinxiDao extends BaseMapper<ZhongzixinxiEntity> {
	
	List<ZhongzixinxiVO> selectListVO(@Param("ew") Wrapper<ZhongzixinxiEntity> wrapper);
	
	ZhongzixinxiVO selectVO(@Param("ew") Wrapper<ZhongzixinxiEntity> wrapper);
	
	List<ZhongzixinxiView> selectListView(@Param("ew") Wrapper<ZhongzixinxiEntity> wrapper);

	List<ZhongzixinxiView> selectListView(Pagination page,@Param("ew") Wrapper<ZhongzixinxiEntity> wrapper);

	
	ZhongzixinxiView selectView(@Param("ew") Wrapper<ZhongzixinxiEntity> wrapper);
	

}
