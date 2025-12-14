package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.ZhongzixinxiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.ZhongzixinxiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.ZhongzixinxiView;


/**
 * 种子信息
 *
 * @author 
 * @email 
 * @date 2025-04-02 08:04:23
 */
public interface ZhongzixinxiService extends IService<ZhongzixinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ZhongzixinxiVO> selectListVO(Wrapper<ZhongzixinxiEntity> wrapper);
   	
   	ZhongzixinxiVO selectVO(@Param("ew") Wrapper<ZhongzixinxiEntity> wrapper);
   	
   	List<ZhongzixinxiView> selectListView(Wrapper<ZhongzixinxiEntity> wrapper);
   	
   	ZhongzixinxiView selectView(@Param("ew") Wrapper<ZhongzixinxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ZhongzixinxiEntity> wrapper);

   	

}

