package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.ZhongzileixingEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.ZhongzileixingVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.ZhongzileixingView;


/**
 * 种子类型
 *
 * @author 
 * @email 
 * @date 2025-04-02 08:04:23
 */
public interface ZhongzileixingService extends IService<ZhongzileixingEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ZhongzileixingVO> selectListVO(Wrapper<ZhongzileixingEntity> wrapper);
   	
   	ZhongzileixingVO selectVO(@Param("ew") Wrapper<ZhongzileixingEntity> wrapper);
   	
   	List<ZhongzileixingView> selectListView(Wrapper<ZhongzileixingEntity> wrapper);
   	
   	ZhongzileixingView selectView(@Param("ew") Wrapper<ZhongzileixingEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ZhongzileixingEntity> wrapper);

   	

}

