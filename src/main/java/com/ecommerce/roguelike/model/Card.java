package com.ecommerce.roguelike.model;

import java.util.ArrayList;
import java.util.List;

/**
 * 卡牌类
 * 定义游戏中的卡牌属性和效果
 * 
 * @author 电商运营游戏开发团队
 */
public class Card {
    private String id;
    private String name;
    private String description;
    private CardType type;
    private int cost; // 打出卡牌的消耗（如广告费、时间等）
    private int flowGain; // 流量增益
    private int conversionBoost; // 转化率提升
    private int energyGain; // 能量增益（用于能量恢复卡牌）
    private int riskLevel; // 风险等级（0-100，越高越容易被平台惩罚）
    private List<String> comboIds; // 可以形成连招的卡牌ID列表
    private boolean isUsed;
    private String color; // 卡牌颜色，用于UI显示

    /**
     * 默认构造函数
     */
    public Card() {
        this.comboIds = new ArrayList<>();
        this.isUsed = false;
        this.color = "#3498db";
        this.energyGain = 0;
    }

    /**
     * 带参数的构造函数
     */
    public Card(String id, String name, String description, CardType type,
                int cost, int flowGain, int conversionBoost, int riskLevel) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.type = type;
        this.cost = cost;
        this.flowGain = flowGain;
        this.conversionBoost = conversionBoost;
        this.riskLevel = riskLevel;
        this.energyGain = 0;
        this.comboIds = new ArrayList<>();
        this.isUsed = false;
        setColorByType(type);
    }
    
    /**
     * 带能量增益的构造函数（用于能量恢复卡牌）
     */
    public Card(String id, String name, String description, CardType type,
                int cost, int energyGain) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.type = type;
        this.cost = cost;
        this.flowGain = 0;
        this.conversionBoost = 0;
        this.energyGain = energyGain;
        this.riskLevel = 0;
        this.comboIds = new ArrayList<>();
        this.isUsed = false;
        setColorByType(type);
    }

    /**
     * 根据卡牌类型设置默认颜色
     */
    private void setColorByType(CardType type) {
        switch (type) {
            case VISUAL_MARKETING:
                this.color = "#e74c3c"; // 红色
                break;
            case SEO_KEYWORD:
                this.color = "#3498db"; // 蓝色
                break;
            case AB_TEST:
                this.color = "#2ecc71"; // 绿色
                break;
            case EXTREME_MAIN_IMAGE:
                this.color = "#9b59b6"; // 紫色
                break;
            case TRAIN:
                this.color = "#f39c12"; // 橙色
                break;
            case LIVE_STREAM:
                this.color = "#e91e63"; // 粉色
                break;
            case COUPON:
                this.color = "#00bcd4"; // 青色
                break;
            case FAN_OPERATION:
                this.color = "#607d8b"; // 灰色
                break;
            case ENERGY_BOOST:
                this.color = "#ffd700"; // 金色
                break;
            default:
                this.color = "#3498db"; // 默认蓝色
                break;
        }
    }

    /**
     * 使用卡牌
     * @param player 玩家
     * @param platform 平台状态
     * @return 是否使用成功
     */
    public boolean use(Player player, PlatformState platform) {
        if (isUsed) {
            return false;
        }
        
        // 能量恢复卡牌特殊处理：0消耗，增加能量（可以超过上限）
        if (type == CardType.ENERGY_BOOST) {
            // 增加能量，不限制上限
            player.setEnergy(player.getEnergy() + energyGain);
            isUsed = true;
            return true;
        }
        
        // 其他卡牌需要消耗能量
        if (player.getEnergy() < cost) {
            return false;
        }
        
        // 消耗能量
        player.setEnergy(player.getEnergy() - cost);
        
        // 增加流量
        player.setCurrentFlow(player.getCurrentFlow() + flowGain);
        
        // 提升转化率
        player.setConversionRate(player.getConversionRate() + conversionBoost);
        
        // 标记为已使用
        isUsed = true;
        
        return true;
    }

    /**
     * 检查是否可以与指定卡牌形成连招
     * @param card 另一张卡牌
     * @return 是否可以形成连招
     */
    public boolean canComboWith(Card card) {
        return comboIds.contains(card.getId());
    }

    /**
     * 添加连招卡牌ID
     * @param cardId 卡牌ID
     */
    public void addComboCard(String cardId) {
        if (!comboIds.contains(cardId)) {
            comboIds.add(cardId);
        }
    }

    // Getter 和 Setter 方法
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public CardType getType() {
        return type;
    }

    public void setType(CardType type) {
        this.type = type;
        setColorByType(type);
    }

    public int getCost() {
        return cost;
    }

    public void setCost(int cost) {
        this.cost = cost;
    }

    public int getFlowGain() {
        return flowGain;
    }

    public void setFlowGain(int flowGain) {
        this.flowGain = flowGain;
    }

    public int getConversionBoost() {
        return conversionBoost;
    }

    public void setConversionBoost(int conversionBoost) {
        this.conversionBoost = conversionBoost;
    }

    public int getEnergyGain() {
        return energyGain;
    }

    public void setEnergyGain(int energyGain) {
        this.energyGain = energyGain;
    }

    public int getRiskLevel() {
        return riskLevel;
    }

    public void setRiskLevel(int riskLevel) {
        this.riskLevel = riskLevel;
    }

    public List<String> getComboIds() {
        return comboIds;
    }

    public void setComboIds(List<String> comboIds) {
        this.comboIds = comboIds;
    }

    public boolean isUsed() {
        return isUsed;
    }

    public void setUsed(boolean used) {
        isUsed = used;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    @Override
    public String toString() {
        return "Card{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", type=" + type +
                ", cost=" + cost +
                ", flowGain=" + flowGain +
                ", conversionBoost=" + conversionBoost +
                ", riskLevel=" + riskLevel +
                '}';
    }
}