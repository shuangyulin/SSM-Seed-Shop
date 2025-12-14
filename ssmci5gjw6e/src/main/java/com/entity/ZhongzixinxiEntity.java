package com.entity;

import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.lang.reflect.InvocationTargetException;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.beanutils.BeanUtils;
import com.baomidou.mybatisplus.annotations.TableField;
import com.baomidou.mybatisplus.enums.FieldFill;
import com.baomidou.mybatisplus.enums.IdType;


/**
 * 种子信息
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2025-04-02 08:04:23
 */
@TableName("zhongzixinxi")
public class ZhongzixinxiEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public ZhongzixinxiEntity() {
		
	}
	
	public ZhongzixinxiEntity(T t) {
		try {
			BeanUtils.copyProperties(this, t);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	/**
	 * 主键id
	 */
    @TableId(type = IdType.AUTO)
	private Long id;
	/**
	 * 种子编号
	 */
					
	private String zhongzibianhao;
	
	/**
	 * 种子名称
	 */
					
	private String zhongzimingcheng;
	
	/**
	 * 图片
	 */
					
	private String tupian;
	
	/**
	 * 保存类型
	 */
					
	private String baocunleixing;
	
	/**
	 * 种子类型
	 */
					
	private String zhongzileixing;
	
	/**
	 * 保存方式
	 */
					
	private String baocunfangshi;
	
	/**
	 * 种子特点
	 */
					
	private String zhongzitedian;
	
	/**
	 * 种植详情
	 */
					
	private String zhongzhixiangqing;
	
	/**
	 * 商家账号
	 */
					
	private String shangjiazhanghao;
	
	/**
	 * 单限
	 */
					
	private Integer onelimittimes;
	
	/**
	 * 库存
	 */
					
	private Integer alllimittimes;
	
	/**
	 * 是否审核
	 */
					
	private String sfsh;
	
	/**
	 * 审核回复
	 */
					
	private String shhf;
	
	/**
	 * 最近点击时间
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 		
	private Date clicktime;
	
	/**
	 * 点击次数
	 */
					
	private Integer clicknum;
	
	/**
	 * 评论数
	 */
					
	private Integer discussnum;
	
	/**
	 * 价格
	 */
					
	private Double price;
	
	/**
	 * 是否上架(1:上架，0:下架)
	 */
					
	private Integer onshelves;
	
	/**
	 * 收藏数
	 */
					
	private Integer storeupnum;
	
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

	public Date getAddtime() {
		return addtime;
	}
	public void setAddtime(Date addtime) {
		this.addtime = addtime;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
	/**
	 * 设置：种子编号
	 */
	public void setZhongzibianhao(String zhongzibianhao) {
		this.zhongzibianhao = zhongzibianhao;
	}
	/**
	 * 获取：种子编号
	 */
	public String getZhongzibianhao() {
		return zhongzibianhao;
	}
	/**
	 * 设置：种子名称
	 */
	public void setZhongzimingcheng(String zhongzimingcheng) {
		this.zhongzimingcheng = zhongzimingcheng;
	}
	/**
	 * 获取：种子名称
	 */
	public String getZhongzimingcheng() {
		return zhongzimingcheng;
	}
	/**
	 * 设置：图片
	 */
	public void setTupian(String tupian) {
		this.tupian = tupian;
	}
	/**
	 * 获取：图片
	 */
	public String getTupian() {
		return tupian;
	}
	/**
	 * 设置：保存类型
	 */
	public void setBaocunleixing(String baocunleixing) {
		this.baocunleixing = baocunleixing;
	}
	/**
	 * 获取：保存类型
	 */
	public String getBaocunleixing() {
		return baocunleixing;
	}
	/**
	 * 设置：种子类型
	 */
	public void setZhongzileixing(String zhongzileixing) {
		this.zhongzileixing = zhongzileixing;
	}
	/**
	 * 获取：种子类型
	 */
	public String getZhongzileixing() {
		return zhongzileixing;
	}
	/**
	 * 设置：保存方式
	 */
	public void setBaocunfangshi(String baocunfangshi) {
		this.baocunfangshi = baocunfangshi;
	}
	/**
	 * 获取：保存方式
	 */
	public String getBaocunfangshi() {
		return baocunfangshi;
	}
	/**
	 * 设置：种子特点
	 */
	public void setZhongzitedian(String zhongzitedian) {
		this.zhongzitedian = zhongzitedian;
	}
	/**
	 * 获取：种子特点
	 */
	public String getZhongzitedian() {
		return zhongzitedian;
	}
	/**
	 * 设置：种植详情
	 */
	public void setZhongzhixiangqing(String zhongzhixiangqing) {
		this.zhongzhixiangqing = zhongzhixiangqing;
	}
	/**
	 * 获取：种植详情
	 */
	public String getZhongzhixiangqing() {
		return zhongzhixiangqing;
	}
	/**
	 * 设置：商家账号
	 */
	public void setShangjiazhanghao(String shangjiazhanghao) {
		this.shangjiazhanghao = shangjiazhanghao;
	}
	/**
	 * 获取：商家账号
	 */
	public String getShangjiazhanghao() {
		return shangjiazhanghao;
	}
	/**
	 * 设置：单限
	 */
	public void setOnelimittimes(Integer onelimittimes) {
		this.onelimittimes = onelimittimes;
	}
	/**
	 * 获取：单限
	 */
	public Integer getOnelimittimes() {
		return onelimittimes;
	}
	/**
	 * 设置：库存
	 */
	public void setAlllimittimes(Integer alllimittimes) {
		this.alllimittimes = alllimittimes;
	}
	/**
	 * 获取：库存
	 */
	public Integer getAlllimittimes() {
		return alllimittimes;
	}
	/**
	 * 设置：是否审核
	 */
	public void setSfsh(String sfsh) {
		this.sfsh = sfsh;
	}
	/**
	 * 获取：是否审核
	 */
	public String getSfsh() {
		return sfsh;
	}
	/**
	 * 设置：审核回复
	 */
	public void setShhf(String shhf) {
		this.shhf = shhf;
	}
	/**
	 * 获取：审核回复
	 */
	public String getShhf() {
		return shhf;
	}
	/**
	 * 设置：最近点击时间
	 */
	public void setClicktime(Date clicktime) {
		this.clicktime = clicktime;
	}
	/**
	 * 获取：最近点击时间
	 */
	public Date getClicktime() {
		return clicktime;
	}
	/**
	 * 设置：点击次数
	 */
	public void setClicknum(Integer clicknum) {
		this.clicknum = clicknum;
	}
	/**
	 * 获取：点击次数
	 */
	public Integer getClicknum() {
		return clicknum;
	}
	/**
	 * 设置：评论数
	 */
	public void setDiscussnum(Integer discussnum) {
		this.discussnum = discussnum;
	}
	/**
	 * 获取：评论数
	 */
	public Integer getDiscussnum() {
		return discussnum;
	}
	/**
	 * 设置：价格
	 */
	public void setPrice(Double price) {
		this.price = price;
	}
	/**
	 * 获取：价格
	 */
	public Double getPrice() {
		return price;
	}
	/**
	 * 设置：是否上架(1:上架，0:下架)
	 */
	public void setOnshelves(Integer onshelves) {
		this.onshelves = onshelves;
	}
	/**
	 * 获取：是否上架(1:上架，0:下架)
	 */
	public Integer getOnshelves() {
		return onshelves;
	}
	/**
	 * 设置：收藏数
	 */
	public void setStoreupnum(Integer storeupnum) {
		this.storeupnum = storeupnum;
	}
	/**
	 * 获取：收藏数
	 */
	public Integer getStoreupnum() {
		return storeupnum;
	}

}
