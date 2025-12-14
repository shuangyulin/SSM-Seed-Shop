package com.entity.view;

import com.entity.ZhongzileixingEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 种子类型
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2025-04-02 08:04:23
 */
@TableName("zhongzileixing")
public class ZhongzileixingView  extends ZhongzileixingEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public ZhongzileixingView(){
	}
 
 	public ZhongzileixingView(ZhongzileixingEntity zhongzileixingEntity){
 	try {
			BeanUtils.copyProperties(this, zhongzileixingEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
