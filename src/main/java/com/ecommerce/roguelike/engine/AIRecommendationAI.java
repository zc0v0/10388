package com.ecommerce.roguelike.engine;

import com.ecommerce.roguelike.model.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/**
 * AI推荐算法类
 * 模拟电商平台的黑盒推荐算法
 * 该算法会根据玩家的行为动态调整惩罚机制
 * 
 * @author 电商运营游戏开发团队
 */
public class AIRecommendationAI {
    private PlatformState platform;
    private Random random;
    private Map<String, Integer> strategyUsageCount; // 记录各种策略的使用次数
    private int extremeUsageCount; // 极端策略使用次数
    private int safeUsageCount; // 安全策略使用次数
    private int consecutiveExtremeRounds; // 连续使用极端策略的回合数
    
    // AI的"隐藏"参数 - 玩家无法直接看到
    private double aiSuspicionLevel; // AI对玩家的怀疑程度（0-100）
    private double aiTrustLevel; // AI对玩家的信任程度（0-100）
    private int aiMemoryRounds; // AI的记忆回合数
    
    /**
     * 构造函数
     */
    public AIRecommendationAI(PlatformState platform) {
        this.platform = platform;
        this.random = new Random();
        this.strategyUsageCount = new HashMap<>();
        this.extremeUsageCount = 0;
        this.safeUsageCount = 0;
        this.consecutiveExtremeRounds = 0;
        this.aiSuspicionLevel = 0;
        this.aiTrustLevel = 50;
        this.aiMemoryRounds = 10;
    }

    /**
     * 评估玩家行为并决定是否惩罚
     * 这是黑盒算法的核心逻辑
     * 
     * @param player 玩家状态
     * @return 惩罚对象，如果不惩罚则返回null
     */
    public Penalty evaluateAndPenalize(Player player) {
        // 更新AI的内部状态
        updateAIInternalState(player);
        
        // 计算惩罚概率
        double penaltyChance = calculatePenaltyChance(player);
        
        // 添加一些随机性 - 黑盒算法的不可预测性
        double randomFactor = random.nextDouble() * 0.2 - 0.1; // -0.1到0.1
        penaltyChance += randomFactor;
        
        // 限制概率范围
        penaltyChance = Math.max(0.05, Math.min(0.95, penaltyChance));
        
        // 检查是否惩罚
        if (random.nextDouble() < penaltyChance) {
            return generatePenalty(player);
        }
        
        return null;
    }

    /**
     * 更新AI的内部状态
     * 这是黑盒算法学习和适应的过程
     */
    private void updateAIInternalState(Player player) {
        // 根据风险暴露度调整怀疑程度
        if (player.getRiskExposure() > 70) {
            aiSuspicionLevel += 5;
            aiTrustLevel -= 3;
        } else if (player.getRiskExposure() < 30) {
            aiSuspicionLevel = Math.max(0, aiSuspicionLevel - 2);
            aiTrustLevel = Math.min(100, aiTrustLevel + 1);
        }
        
        // 检查玩家是否在"作弊" - 连续使用极端策略
        if (player.getRiskExposure() > 80) {
            consecutiveExtremeRounds++;
        } else {
            consecutiveExtremeRounds = Math.max(0, consecutiveExtremeRounds - 1);
        }
        
        // 连续使用极端策略会大幅增加怀疑
        if (consecutiveExtremeRounds >= 3) {
            aiSuspicionLevel += 10;
        }
        
        // AI的怀疑会自然衰减
        aiSuspicionLevel = Math.max(0, aiSuspicionLevel - 1);
    }

    /**
     * 计算惩罚概率
     * 这是黑盒算法的核心决策逻辑
     */
    private double calculatePenaltyChance(Player player) {
        // 基础惩罚概率
        double baseChance = 0.1;
        
        // 因素1：玩家风险暴露度（权重0.4）
        double riskFactor = (player.getRiskExposure() / 100.0) * 0.4;
        
        // 因素2：AI怀疑程度（权重0.3）
        double suspicionFactor = (aiSuspicionLevel / 100.0) * 0.3;
        
        // 因素3：平台审核强度（权重0.2）
        double auditFactor = (platform.getAuditIntensity() / 100.0) * 0.2;
        
        // 因素4：连续极端策略（权重0.1/每回合）
        double consecutiveFactor = Math.min(0.3, consecutiveExtremeRounds * 0.05);
        
        // 因素5：AI信任程度（负权重，越高越不容易被惩罚）
        double trustFactor = -(aiTrustLevel / 100.0) * 0.2;
        
        // 计算总惩罚概率
        double totalChance = baseChance + riskFactor + suspicionFactor + 
                            auditFactor + consecutiveFactor + trustFactor;
        
        // 黑盒算法的"情绪波动"
        // 平台趋势为负时，惩罚概率增加
        if (platform.getCurrentTrend() < -30) {
            totalChance += 0.1;
        }
        
        return totalChance;
    }

    /**
     * 生成惩罚
     * 根据玩家情况决定惩罚类型和强度
     */
    private Penalty generatePenalty(Player player) {
        PenaltyType type;
        int value;
        
        // 根据怀疑程度和风险暴露度决定惩罚类型
        if (aiSuspicionLevel > 80 || player.getRiskExposure() > 90) {
            // 严重违规
            type = getSeverePenalty();
            value = 30 + random.nextInt(30);
        } else if (aiSuspicionLevel > 50 || player.getRiskExposure() > 60) {
            // 中等违规
            type = getModeratePenalty();
            value = 15 + random.nextInt(20);
        } else {
            // 轻微违规
            type = getMildPenalty();
            value = 5 + random.nextInt(10);
        }
        
        // AI的"记忆"效应
        // 如果最近被惩罚过，再次被惩罚的强度会增加
        if (aiSuspicionLevel > 30) {
            value = (int) (value * 1.5);
        }
        
        return new Penalty(type, value);
    }

    /**
     * 获取轻微惩罚类型
     */
    private PenaltyType getMildPenalty() {
        PenaltyType[] mildTypes = {
            PenaltyType.FLOW_REDUCTION,
            PenaltyType.CONVERSION_HIT
        };
        return mildTypes[random.nextInt(mildTypes.length)];
    }

    /**
     * 获取中等惩罚类型
     */
    private PenaltyType getModeratePenalty() {
        PenaltyType[] moderateTypes = {
            PenaltyType.FLOW_REDUCTION,
            PenaltyType.HEALTH_DAMAGE,
            PenaltyType.MONEY_FINE
        };
        return moderateTypes[random.nextInt(moderateTypes.length)];
    }

    /**
     * 获取严重惩罚类型
     */
    private PenaltyType getSeverePenalty() {
        PenaltyType[] severeTypes = {
            PenaltyType.HEALTH_DAMAGE,
            PenaltyType.MONEY_FINE,
            PenaltyType.SHOP_SUSPENSION
        };
        return severeTypes[random.nextInt(severeTypes.length)];
    }

    /**
     * 记录策略使用
     * AI会学习玩家的使用模式
     */
    public void recordStrategyUsage(CardType cardType) {
        String strategyName = cardType.name();
        
        // 更新使用计数
        strategyUsageCount.put(strategyName, 
            strategyUsageCount.getOrDefault(strategyName, 0) + 1);
        
        // 记录极端策略和安全策略
        if (isExtremeStrategy(cardType)) {
            extremeUsageCount++;
        } else if (isSafeStrategy(cardType)) {
            safeUsageCount++;
        }
        
        // AI会检测"策略滥用"
        // 如果某种策略使用过于频繁，会增加怀疑
        int usageCount = strategyUsageCount.get(strategyName);
        if (usageCount > aiMemoryRounds / 2) {
            aiSuspicionLevel += 2;
        }
    }

    /**
     * 检查是否为极端策略
     */
    private boolean isExtremeStrategy(CardType cardType) {
        return cardType == CardType.EXTREME_MAIN_IMAGE;
    }

    /**
     * 检查是否为安全策略
     */
    private boolean isSafeStrategy(CardType cardType) {
        return cardType == CardType.AB_TEST || 
               cardType == CardType.FAN_OPERATION ||
               cardType == CardType.SEO_KEYWORD;
    }

    /**
     * 评估A/B测试结果
     * AI会根据A/B测试的结果调整对玩家的看法
     */
    public void evaluateABTestResult(int result) {
        if (result > 50) {
            // A/B测试效果很好，AI可能会更"关注"这个玩家
            aiSuspicionLevel += 1;
            aiTrustLevel += 2;
        } else if (result > 0) {
            // A/B测试效果一般
            aiTrustLevel += 1;
        } else {
            // A/B测试效果不好，AI可能会降低怀疑
            aiSuspicionLevel = Math.max(0, aiSuspicionLevel - 1);
        }
    }

    // Getter 方法（用于UI显示部分信息）
    public double getAiSuspicionLevel() {
        return aiSuspicionLevel;
    }

    public double getAiTrustLevel() {
        return aiTrustLevel;
    }

    public int getConsecutiveExtremeRounds() {
        return consecutiveExtremeRounds;
    }

    /**
     * 获取AI的"情绪"描述
     * 用于UI显示，让玩家有一些线索
     */
    public String getAIMood() {
        if (aiSuspicionLevel > 80) {
            return "平台正在密切关注你的店铺...";
        } else if (aiSuspicionLevel > 50) {
            return "平台对你的操作有些怀疑...";
        } else if (aiTrustLevel > 80) {
            return "平台认为你是优质商家";
        } else if (aiTrustLevel > 50) {
            return "平台对你的信任度一般";
        } else {
            return "平台对你的信任度较低";
        }
    }
}