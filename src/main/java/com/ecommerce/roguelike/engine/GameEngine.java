package com.ecommerce.roguelike.engine;

import com.ecommerce.roguelike.model.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * 游戏引擎类
 * 控制游戏的核心逻辑和流程
 * 
 * @author 电商运营游戏开发团队
 */
public class GameEngine {
    private Player player;
    private PlatformState platform;
    private CardFactory cardFactory;
    private ComboSystem comboSystem;
    private List<Card> handCards;
    private List<Card> selectedCards;
    private int currentRound;
    private int maxRounds;
    private int targetFlow;
    private boolean isGameOver;
    private boolean isVictory;
    private List<String> gameLog;
    private Random random;
    private AIRecommendationAI aiAI;

    /**
     * 默认构造函数
     */
    public GameEngine() {
        this.random = new Random();
        this.cardFactory = new CardFactory();
        this.comboSystem = new ComboSystem();
        this.currentRound = 1;
        this.maxRounds = 20;
        this.targetFlow = 5000;
        this.isGameOver = false;
        this.isVictory = false;
        this.gameLog = new ArrayList<>();
        this.selectedCards = new ArrayList<>();
        
        // 初始化游戏
        initializeGame();
    }

    /**
     * 初始化游戏
     */
    private void initializeGame() {
        // 创建玩家
        this.player = new Player();
        
        // 创建平台状态
        this.platform = new PlatformState();
        
        // 创建AI推荐算法
        this.aiAI = new AIRecommendationAI(platform);
        
        // 生成初始手牌
        this.handCards = cardFactory.createInitialHand();
        
        // 设置连招
        cardFactory.setupCombos(handCards);
        
        // 玩家设置手牌
        player.setHandCards(handCards);
        
        addLog("游戏开始！欢迎来到电商运营黑盒算法Roguelike卡牌游戏！");
        addLog("目标：在" + maxRounds + "回合内达成" + targetFlow + "流量爆单！");
        addLog("提示：合理使用卡牌连招，在风险和收益间寻找平衡！");
    }

    /**
     * 添加游戏日志
     * @param message 日志消息
     */
    private void addLog(String message) {
        gameLog.add("【回合" + currentRound + "】 " + message);
    }

    /**
     * 选择卡牌
     * @param card 要选择的卡牌
     * @return 是否选择成功
     */
    public boolean selectCard(Card card) {
        if (isGameOver) {
            return false;
        }
        
        if (!handCards.contains(card) || card.isUsed()) {
            return false;
        }
        
        // 检查是否已经选择
        if (selectedCards.contains(card)) {
            selectedCards.remove(card);
            return true;
        }
        
        // 检查能量是否足够
        int totalCost = calculateSelectedCost();
        if (totalCost + card.getCost() > player.getEnergy()) {
            addLog("能量不足！无法选择更多卡牌。");
            return false;
        }
        
        selectedCards.add(card);
        return true;
    }

    /**
     * 计算已选择卡牌的总消耗
     * @return 总消耗
     */
    private int calculateSelectedCost() {
        int total = 0;
        for (Card card : selectedCards) {
            total += card.getCost();
        }
        return total;
    }

    /**
     * 执行选中的卡牌
     * @return 是否执行成功
     */
    public boolean executeSelectedCards() {
        if (isGameOver) {
            return false;
        }
        
        if (selectedCards.isEmpty()) {
            addLog("请先选择要打出的卡牌！");
            return false;
        }
        
        // 检查是否有连招
        ComboResult comboResult = comboSystem.checkCombo(selectedCards);
        
        if (comboResult.isCombo()) {
            addLog("触发连招！" + comboResult.getComboName() + "！");
            addLog(comboResult.getDescription());
        }
        
        // 执行所有选中的卡牌
        int totalFlowGain = 0;
        int totalConversionBoost = 0;
        int totalRisk = 0;
        
        for (Card card : selectedCards) {
            if (player.useCard(card, platform)) {
                int flowGain = card.getFlowGain();
                int conversionBoost = card.getConversionBoost();
                int risk = card.getRiskLevel();
                
                // 如果有连招，应用连招效果
                if (comboResult.isCombo()) {
                    flowGain = (int) (flowGain * comboResult.getFlowMultiplier());
                    conversionBoost = (int) (conversionBoost * comboResult.getConversionMultiplier());
                    risk = (int) (risk * comboResult.getRiskMultiplier());
                }
                
                totalFlowGain += flowGain;
                totalConversionBoost += conversionBoost;
                totalRisk += risk;
                
                addLog("打出卡牌【" + card.getName() + "】：流量+" + flowGain + 
                        "，转化率+" + conversionBoost + "，风险+" + (risk/2));
            }
        }
        
        // 清空选中状态
        selectedCards.clear();
        
        return true;
    }

    /**
     * 结束当前回合
     */
    public void endTurn() {
        if (isGameOver) {
            return;
        }
        
        // 计算本回合收入
        int income = player.calculateIncome();
        addLog("本回合收入：¥" + income);
        
        // 更新平台状态
        platform.updateState(player);
        
        // AI推荐算法评估并可能执行惩罚
        Penalty penalty = aiAI.evaluateAndPenalize(player);
        if (penalty != null) {
            player.takePenalty(penalty);
            addLog("【平台警告】" + penalty.getMessage());
            addLog("受到惩罚：" + getPenaltyDescription(penalty));
        }
        
        // 检查游戏结束条件
        checkGameOver();
        
        if (!isGameOver) {
            // 开始新回合
            player.startNewRound();
            currentRound++;
            
            // 抽取新卡牌
            drawNewCard();
            
            addLog("进入第" + currentRound + "回合");
        }
    }

    /**
     * 获取惩罚描述
     * @param penalty 惩罚对象
     * @return 惩罚描述
     */
    private String getPenaltyDescription(Penalty penalty) {
        switch (penalty.getType()) {
            case FLOW_REDUCTION:
                return "流量减少 " + penalty.getValue();
            case HEALTH_DAMAGE:
                return "店铺健康度下降 " + penalty.getValue();
            case MONEY_FINE:
                return "罚款 ¥" + penalty.getValue();
            case CONVERSION_HIT:
                return "转化率下降 " + penalty.getValue() + "%";
            case SHOP_SUSPENSION:
                return "店铺暂时封禁！";
            default:
                return "未知惩罚";
        }
    }

    /**
     * 抽取新卡牌
     */
    private void drawNewCard() {
        // 根据等级决定卡牌质量
        int minQuality = 1;
        int maxQuality = Math.min(5, player.getLevel() + 1);
        
        Card newCard = cardFactory.createRandomCard(minQuality, maxQuality);
        handCards.add(newCard);
        cardFactory.setupCombos(handCards);
        
        addLog("获得新卡牌：【" + newCard.getName() + "】");
    }

    /**
     * 检查游戏是否结束
     */
    private void checkGameOver() {
        // 检查失败条件
        if (!player.isAlive()) {
            isGameOver = true;
            isVictory = false;
            addLog("游戏结束！你的店铺已无法继续运营...");
            addLog("最终成绩：坚持了" + currentRound + "回合，最高流量" + player.getCurrentFlow());
            return;
        }
        
        // 检查胜利条件
        if (player.isExplosive(targetFlow)) {
            isGameOver = true;
            isVictory = true;
            addLog("恭喜！爆单成功！");
            addLog("你成功在第" + currentRound + "回合达成了" + targetFlow + "流量爆单！");
            return;
        }
        
        // 检查回合数
        if (currentRound >= maxRounds) {
            isGameOver = true;
            isVictory = false;
            addLog("游戏结束！时间耗尽，未能达成爆单目标。");
            addLog("最终成绩：最高流量" + player.getCurrentFlow() + "，目标流量" + targetFlow);
        }
    }

    /**
     * 重新开始游戏
     */
    public void restartGame() {
        currentRound = 1;
        isGameOver = false;
        isVictory = false;
        gameLog.clear();
        selectedCards.clear();
        
        initializeGame();
    }

    // Getter 方法
    public Player getPlayer() {
        return player;
    }

    public PlatformState getPlatform() {
        return platform;
    }

    public List<Card> getHandCards() {
        return handCards;
    }

    public List<Card> getSelectedCards() {
        return selectedCards;
    }

    public int getCurrentRound() {
        return currentRound;
    }

    public int getMaxRounds() {
        return maxRounds;
    }

    public int getTargetFlow() {
        return targetFlow;
    }

    public boolean isGameOver() {
        return isGameOver;
    }

    public boolean isVictory() {
        return isVictory;
    }

    public List<String> getGameLog() {
        return gameLog;
    }

    public AIRecommendationAI getAiAI() {
        return aiAI;
    }
}