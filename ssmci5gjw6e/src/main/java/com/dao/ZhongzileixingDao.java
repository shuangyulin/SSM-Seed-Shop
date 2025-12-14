package com.dao;

import com.entity.ZhongzileixingEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.ZhongzileixingVO;
import com.entity.view.ZhongzileixingView;


/**
 * 种子类型
 * 
 * @author 
 * @email 
 * @date 2025-04-02 08:04:23
 */
public interface ZhongzileixingDao extends BaseMapper<ZhongzileixingEntity> {
	
	List<ZhongzileixingVO> selectListVO(@Param("ew") Wrapper<ZhongzileixingEntity> wrapper);
	
	ZhongzileixingVO selectVO(@Param("ew") Wrapper<ZhongzileixingEntity> wrapper);
	
	List<ZhongzileixingView> selectListView(@Param("ew") Wrapper<ZhongzileixingEntity> wrapper);

	List<ZhongzileixingView> selectListView(Pagination page,@Param("ew") Wrapper<ZhongzileixingEntity> wrapper);

	
	ZhongzileixingView selectView(@Param("ew") Wrapper<ZhongzileixingEntity> wrapper);
	

}
