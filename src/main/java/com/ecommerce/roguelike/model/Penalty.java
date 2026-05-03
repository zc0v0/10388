package com.ecommerce.roguelike.model;

/**
 * 惩罚类
 * 表示平台对玩家的惩罚
 * 
 * @author 电商运营游戏开发团队
 */
public class Penalty {
    private PenaltyType type;
    private int value;
    private String message;

    /**
     * 默认构造函数
     */
    public Penalty() {
        this.type = PenaltyType.FLOW_REDUCTION;
        this.value = 10;
        this.message = "平台检测到异常操作";
    }

    /**
     * 带参数的构造函数
     */
    public Penalty(PenaltyType type, int value) {
        this.type = type;
        this.value = value;
        generateMessage();
    }

    /**
     * 根据惩罚类型生成消息
     */
    private void generateMessage() {
        switch (type) {
            case FLOW_REDUCTION:
                message = "平台认为你的推广方式存在违规嫌疑，暂时降低了你的流量推荐权重。";
                break;
            case HEALTH_DAMAGE:
                message = "你的店铺因多次违规操作，信誉度下降，店铺健康度受损。";
                break;
            case MONEY_FINE:
                message = "平台检测到你的操作违反了广告投放规范，扣除了部分推广费用。";
                break;
            case CONVERSION_HIT:
                message = "用户对你的营销方式产生了反感，转化率受到影响。";
                break;
            case SHOP_SUSPENSION:
                message = "严重违规！你的店铺已被平台暂时限制访问！";
                break;
            default:
                message = "平台对店铺进行了一般性检查。";
                break;
        }
    }

    // Getter 和 Setter 方法
    public PenaltyType getType() {
        return type;
    }

    public void setType(PenaltyType type) {
        this.type = type;
        generateMessage();
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    @Override
    public String toString() {
        return "Penalty{" +
                "type=" + type +
                ", value=" + value +
                ", message='" + message + '\'' +
                '}';
    }
}