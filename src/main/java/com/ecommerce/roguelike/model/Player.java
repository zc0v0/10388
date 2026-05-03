package com.ecommerce.roguelike.model;

import java.util.ArrayList;
import java.util.List;

/**
 * 玩家类
 * 表示游戏中的玩家状态
 * 
 * @author 电商运营游戏开发团队
 */
public class Player {
    private String name;
    private int money; // 资金
    private int energy; // 能量（每回合恢复，用于打卡牌）
    private int maxEnergy; // 最大能量
    private int currentFlow; // 当前流量
    private int totalFlow; // 总流量
    private int conversionRate; // 转化率（百分比）
    private int shopHealth; // 店铺健康度（0-100，越低越危险）
    private int riskExposure; // 风险暴露度（0-100，越高越容易被惩罚）
    private int level; // 玩家等级
    private int experience; // 经验值
    private int currentRound; // 当前回合数
    private List<Card> handCards; // 手牌
    private List<Card> usedCards; // 已使用的卡牌

    /**
     * 默认构造函数
     */
    public Player() {
        this.name = "电商运营新手";
        this.money = 10000;
        this.energy = 5;
        this.maxEnergy = 5;
        this.currentFlow = 100;
        this.totalFlow = 100;
        this.conversionRate = 5;
        this.shopHealth = 100;
        this.riskExposure = 0;
        this.level = 1;
        this.experience = 0;
        this.currentRound = 1;
        this.handCards = new ArrayList<>();
        this.usedCards = new ArrayList<>();
    }

    /**
     * 带参数的构造函数
     */
    public Player(String name) {
        this();
        this.name = name;
    }

    /**
     * 开始新回合
     * 恢复能量，重置一些状态
     */
    public void startNewRound() {
        currentRound++;
        // 能量恢复到maxEnergy，但如果超过maxEnergy则保持不变（允许通过能量卡牌超过上限）
        if (energy < maxEnergy) {
            energy = maxEnergy;
        }
        
        // 风险暴露度每回合自然衰减
        riskExposure = Math.max(0, riskExposure - 5);
        
        // 重置所有已使用卡牌的状态
        for (Card card : usedCards) {
            card.setUsed(false);
        }
        usedCards.clear();
    }

    /**
     * 根据流量和转化率计算收入
     * @return 收入金额
     */
    public int calculateIncome() {
        double conversionAmount = currentFlow * (conversionRate / 100.0);
        // 假设每单平均利润100元
        int income = (int) (conversionAmount * 100);
        money += income;
        return income;
    }

    /**
     * 承受平台惩罚
     * @param penalty 惩罚值
     */
    public void takePenalty(Penalty penalty) {
        switch (penalty.getType()) {
            case FLOW_REDUCTION:
                currentFlow = Math.max(0, currentFlow - penalty.getValue());
                break;
            case HEALTH_DAMAGE:
                shopHealth = Math.max(0, shopHealth - penalty.getValue());
                break;
            case MONEY_FINE:
                money = Math.max(0, money - penalty.getValue());
                break;
            case CONVERSION_HIT:
                conversionRate = Math.max(0, conversionRate - penalty.getValue());
                break;
        }
    }

    /**
     * 检查玩家是否存活
     * @return 是否存活
     */
    public boolean isAlive() {
        return shopHealth > 0 && money >= 0;
    }

    /**
     * 检查玩家是否达成爆单目标
     * @param targetFlow 目标流量
     * @return 是否达成
     */
    public boolean isExplosive(int targetFlow) {
        return currentFlow >= targetFlow;
    }

    /**
     * 添加手牌
     * @param card 卡牌
     */
    public void addCard(Card card) {
        handCards.add(card);
    }

    /**
     * 使用卡牌
     * @param card 卡牌
     * @param platform 平台状态
     * @return 是否使用成功
     */
    public boolean useCard(Card card, PlatformState platform) {
        if (handCards.contains(card) && !card.isUsed()) {
            boolean success = card.use(this, platform);
            if (success) {
                usedCards.add(card);
                // 增加风险暴露度
                riskExposure = Math.min(100, riskExposure + card.getRiskLevel() / 2);
            }
            return success;
        }
        return false;
    }

    /**
     * 升级
     * @return 是否升级成功
     */
    public boolean levelUp() {
        int expNeeded = level * 100;
        if (experience >= expNeeded) {
            experience -= expNeeded;
            level++;
            maxEnergy++;
            return true;
        }
        return false;
    }

    // Getter 和 Setter 方法
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getMoney() {
        return money;
    }

    public void setMoney(int money) {
        this.money = money;
    }

    public int getEnergy() {
        return energy;
    }

    public void setEnergy(int energy) {
        this.energy = energy;
    }

    public int getMaxEnergy() {
        return maxEnergy;
    }

    public void setMaxEnergy(int maxEnergy) {
        this.maxEnergy = maxEnergy;
    }

    public int getCurrentFlow() {
        return currentFlow;
    }

    public void setCurrentFlow(int currentFlow) {
        this.currentFlow = currentFlow;
    }

    public int getTotalFlow() {
        return totalFlow;
    }

    public void setTotalFlow(int totalFlow) {
        this.totalFlow = totalFlow;
    }

    public int getConversionRate() {
        return conversionRate;
    }

    public void setConversionRate(int conversionRate) {
        this.conversionRate = conversionRate;
    }

    public int getShopHealth() {
        return shopHealth;
    }

    public void setShopHealth(int shopHealth) {
        this.shopHealth = shopHealth;
    }

    public int getRiskExposure() {
        return riskExposure;
    }

    public void setRiskExposure(int riskExposure) {
        this.riskExposure = riskExposure;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public int getExperience() {
        return experience;
    }

    public void setExperience(int experience) {
        this.experience = experience;
    }

    public int getCurrentRound() {
        return currentRound;
    }

    public void setCurrentRound(int currentRound) {
        this.currentRound = currentRound;
    }

    public List<Card> getHandCards() {
        return handCards;
    }

    public void setHandCards(List<Card> handCards) {
        this.handCards = handCards;
    }

    public List<Card> getUsedCards() {
        return usedCards;
    }

    public void setUsedCards(List<Card> usedCards) {
        this.usedCards = usedCards;
    }

    @Override
    public String toString() {
        return "Player{" +
                "name='" + name + '\'' +
                ", money=" + money +
                ", energy=" + energy +
                ", currentFlow=" + currentFlow +
                ", conversionRate=" + conversionRate +
                ", shopHealth=" + shopHealth +
                ", riskExposure=" + riskExposure +
                ", level=" + level +
                ", currentRound=" + currentRound +
                '}';
    }
}