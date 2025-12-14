package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.DiscusszhongzixinxiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.DiscusszhongzixinxiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.DiscusszhongzixinxiView;


/**
 * 种子信息评论表
 *
 * @author 
 * @email 
 * @date 2025-04-02 08:04:25
 */
public interface DiscusszhongzixinxiService extends IService<DiscusszhongzixinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscusszhongzixinxiVO> selectListVO(Wrapper<DiscusszhongzixinxiEntity> wrapper);
   	
   	DiscusszhongzixinxiVO selectVO(@Param("ew") Wrapper<DiscusszhongzixinxiEntity> wrapper);
   	
   	List<DiscusszhongzixinxiView> selectListView(Wrapper<DiscusszhongzixinxiEntity> wrapper);
   	
   	DiscusszhongzixinxiView selectView(@Param("ew") Wrapper<DiscusszhongzixinxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DiscusszhongzixinxiEntity> wrapper);

   	

}

