package com.ecommerce.roguelike.model;

/**
 * 卡牌类型枚举
 * 定义游戏中所有卡牌的类型
 * 
 * @author 电商运营游戏开发团队
 */
public enum CardType {
    /**
     * 视觉营销素材类型
     * 用于吸引用户点击，提高点击率
     */
    VISUAL_MARKETING,
    
    /**
     * SEO关键词类型
     * 用于优化搜索排名，获取自然流量
     */
    SEO_KEYWORD,
    
    /**
     * A/B测试类型
     * 用于探测平台趋势，降低风险
     */
    AB_TEST,
    
    /**
     * 极致主图类型
     * 用于截流，快速获取流量但风险较高
     */
    EXTREME_MAIN_IMAGE,
    
    /**
     * 直通车类型
     * 付费获取流量
     */
    TRAIN,
    
    /**
     * 直播带货类型
     * 通过直播获取流量和转化
     */
    LIVE_STREAM,
    
    /**
     * 优惠券类型
     * 降低利润但提高转化率
     */
    COUPON,
    
    /**
     * 粉丝运营类型
     * 维护老客户，提高复购率
     */
    FAN_OPERATION,
    
    /**
     * 能量恢复类型
     * 0消耗，恢复能量，可以超过上限
     */
    ENERGY_BOOST
}