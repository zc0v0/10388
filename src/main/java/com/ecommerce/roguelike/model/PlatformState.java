package com.ecommerce.roguelike.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * 平台状态类
 * 表示电商平台的动态状态，包括推荐算法的行为
 * 
 * @author 电商运营游戏开发团队
 */
public class PlatformState {
    private String platformName;
    private int currentTrend; // 当前趋势方向（-100到100，负数代表惩罚趋势，正数代表奖励趋势）
    private int algorithmComplexity; // 算法复杂度（1-10，越高越难预测）
    private int auditIntensity; // 审核强度（0-100，越高越容易被惩罚）
    private int marketHeat; // 市场热度（0-100，越高流量越大）
    private int platformFlowPool; // 平台总流量池
    private int roundCount; // 平台运行回合数
    private List<String> trendingKeywords; // 当前热门关键词
    private List<String> punishedStrategies; // 近期被惩罚的策略
    private Random random;
    private boolean isAbTesting; // 是否正在进行A/B测试
    private String abTestKeyword; // A/B测试的关键词
    private int abTestResult; // A/B测试结果（-100到100，负数效果差，正数效果好）

    /**
     * 默认构造函数
     */
    public PlatformState() {
        this.platformName = "神秘电商平台";
        this.currentTrend = 0;
        this.algorithmComplexity = 5;
        this.auditIntensity = 50;
        this.marketHeat = 50;
        this.platformFlowPool = 10000;
        this.roundCount = 0;
        this.trendingKeywords = new ArrayList<>();
        this.punishedStrategies = new ArrayList<>();
        this.random = new Random();
        this.isAbTesting = false;
        this.abTestKeyword = "";
        this.abTestResult = 0;
        
        // 初始化热门关键词
        initTrendingKeywords();
    }

    /**
     * 初始化热门关键词
     */
    private void initTrendingKeywords() {
        trendingKeywords.add("限时秒杀");
        trendingKeywords.add("买一送一");
        trendingKeywords.add("全网最低价");
        trendingKeywords.add("爆款推荐");
        trendingKeywords.add("新品首发");
        trendingKeywords.add("限时优惠");
        trendingKeywords.add("明星同款");
        trendingKeywords.add("网红爆款");
    }

    /**
     * 每回合更新平台状态
     * 根据玩家的行为动态调整
     * @param player 玩家状态
     */
    public void updateState(Player player) {
        roundCount++;
        
        // 随机调整趋势
        int trendChange = random.nextInt(21) - 10; // -10到10
        currentTrend = Math.max(-100, Math.min(100, currentTrend + trendChange));
        
        // 根据玩家风险暴露度调整审核强度
        if (player.getRiskExposure() > 50) {
            auditIntensity = Math.min(100, auditIntensity + 10);
        } else {
            auditIntensity = Math.max(20, auditIntensity - 2);
        }
        
        // 随机调整市场热度
        int heatChange = random.nextInt(11) - 5; // -5到5
        marketHeat = Math.max(0, Math.min(100, marketHeat + heatChange));
        
        // 动态调整流量池
        platformFlowPool = 10000 + (marketHeat - 50) * 100;
        
        // 每5回合更新一次热门关键词
        if (roundCount % 5 == 0) {
            updateTrendingKeywords();
        }
        
        // 处理A/B测试
        if (isAbTesting) {
            processAbTest(player);
        }
    }

    /**
     * 更新热门关键词
     */
    private void updateTrendingKeywords() {
        List<String> newKeywords = new ArrayList<>();
        String[] keywordPool = {
            "限时秒杀", "买一送一", "全网最低价", "爆款推荐",
            "新品首发", "限时优惠", "明星同款", "网红爆款",
            "限量抢购", "会员专享", "新人礼包", "包邮到家",
            "七天无理由", "正品保障", "假一赔十", "限时折扣"
        };
        
        for (int i = 0; i < 5; i++) {
            int index = random.nextInt(keywordPool.length);
            newKeywords.add(keywordPool[index]);
        }
        
        trendingKeywords = newKeywords;
    }

    /**
     * 开始A/B测试
     * @param keyword 测试的关键词
     */
    public void startAbTest(String keyword) {
        this.isAbTesting = true;
        this.abTestKeyword = keyword;
        this.abTestResult = 0;
    }

    /**
     * 处理A/B测试
     * @param player 玩家
     */
    private void processAbTest(Player player) {
        // 检查关键词是否在热门列表中
        boolean isTrending = trendingKeywords.contains(abTestKeyword);
        
        // 基础成功率
        double baseSuccessRate = 0.5;
        if (isTrending) {
            baseSuccessRate = 0.8;
        }
        
        // 随机波动
        double randomFactor = random.nextDouble() - 0.5;
        double successRate = baseSuccessRate + randomFactor * 0.3;
        
        // 计算结果
        if (random.nextDouble() < successRate) {
            abTestResult = random.nextInt(50) + 30; // 30-80的正向结果
        } else {
            abTestResult = -(random.nextInt(30) + 10); // -10到-40的负向结果
        }
        
        // A/B测试结束
        isAbTesting = false;
    }

    /**
     * 检查玩家是否会受到惩罚
     * @param player 玩家
     * @return 惩罚对象，如果不惩罚则返回null
     */
    public Penalty checkPenalty(Player player) {
        // 基础惩罚概率
        double penaltyChance = 0.1;
        
        // 根据风险暴露度调整惩罚概率
        penaltyChance += (player.getRiskExposure() / 100.0) * 0.5;
        
        // 根据审核强度调整惩罚概率
        penaltyChance += (auditIntensity / 100.0) * 0.3;
        
        // 检查是否命中惩罚
        if (random.nextDouble() < penaltyChance) {
            // 生成惩罚
            PenaltyType[] types = PenaltyType.values();
            PenaltyType penaltyType = types[random.nextInt(types.length)];
            
            // 根据风险暴露度决定惩罚强度
            int baseValue = 10;
            int value = baseValue + (player.getRiskExposure() / 10);
            
            return new Penalty(penaltyType, value);
        }
        
        return null;
    }

    /**
     * 获取当前可分配的流量
     * @param player 玩家
     * @return 可分配流量
     */
    public int getAvailableFlow(Player player) {
        // 基础流量
        int baseFlow = 100;
        
        // 根据市场热度调整
        baseFlow += (marketHeat - 50) * 2;
        
        // 根据玩家转化率调整
        baseFlow += player.getConversionRate() * 5;
        
        // 根据平台趋势调整
        if (currentTrend > 0) {
            baseFlow *= (1 + currentTrend / 200.0);
        } else {
            baseFlow *= (1 + currentTrend / 400.0);
        }
        
        return Math.max(0, baseFlow);
    }

    // Getter 和 Setter 方法
    public String getPlatformName() {
        return platformName;
    }

    public void setPlatformName(String platformName) {
        this.platformName = platformName;
    }

    public int getCurrentTrend() {
        return currentTrend;
    }

    public void setCurrentTrend(int currentTrend) {
        this.currentTrend = currentTrend;
    }

    public int getAlgorithmComplexity() {
        return algorithmComplexity;
    }

    public void setAlgorithmComplexity(int algorithmComplexity) {
        this.algorithmComplexity = algorithmComplexity;
    }

    public int getAuditIntensity() {
        return auditIntensity;
    }

    public void setAuditIntensity(int auditIntensity) {
        this.auditIntensity = auditIntensity;
    }

    public int getMarketHeat() {
        return marketHeat;
    }

    public void setMarketHeat(int marketHeat) {
        this.marketHeat = marketHeat;
    }

    public int getPlatformFlowPool() {
        return platformFlowPool;
    }

    public void setPlatformFlowPool(int platformFlowPool) {
        this.platformFlowPool = platformFlowPool;
    }

    public int getRoundCount() {
        return roundCount;
    }

    public void setRoundCount(int roundCount) {
        this.roundCount = roundCount;
    }

    public List<String> getTrendingKeywords() {
        return trendingKeywords;
    }

    public void setTrendingKeywords(List<String> trendingKeywords) {
        this.trendingKeywords = trendingKeywords;
    }

    public List<String> getPunishedStrategies() {
        return punishedStrategies;
    }

    public void setPunishedStrategies(List<String> punishedStrategies) {
        this.punishedStrategies = punishedStrategies;
    }

    public boolean isAbTesting() {
        return isAbTesting;
    }

    public void setAbTesting(boolean abTesting) {
        isAbTesting = abTesting;
    }

    public String getAbTestKeyword() {
        return abTestKeyword;
    }

    public void setAbTestKeyword(String abTestKeyword) {
        this.abTestKeyword = abTestKeyword;
    }

    public int getAbTestResult() {
        return abTestResult;
    }

    public void setAbTestResult(int abTestResult) {
        this.abTestResult = abTestResult;
    }

    @Override
    public String toString() {
        return "PlatformState{" +
                "platformName='" + platformName + '\'' +
                ", currentTrend=" + currentTrend +
                ", algorithmComplexity=" + algorithmComplexity +
                ", auditIntensity=" + auditIntensity +
                ", marketHeat=" + marketHeat +
                ", platformFlowPool=" + platformFlowPool +
                ", roundCount=" + roundCount +
                ", isAbTesting=" + isAbTesting +
                '}';
    }
}