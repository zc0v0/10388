package com.ecommerce.roguelike.model;

/**
 * 惩罚类型枚举
 * 定义平台对玩家的各种惩罚类型
 * 
 * @author 电商运营游戏开发团队
 */
public enum PenaltyType {
    /**
     * 流量减少
     * 平台降低对玩家店铺的推荐权重，导致流量减少
     */
    FLOW_REDUCTION,
    
    /**
     * 店铺健康度受损
     * 玩家店铺信誉度下降，健康度受损
     */
    HEALTH_DAMAGE,
    
    /**
     * 罚款
     * 平台扣除玩家的推广费用
     */
    MONEY_FINE,
    
    /**
     * 转化率下降
     * 用户对营销方式反感，导致转化率下降
     */
    CONVERSION_HIT,
    
    /**
     * 店铺封禁
     * 严重违规，店铺被平台暂时封禁
     */
    SHOP_SUSPENSION
}