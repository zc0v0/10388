package com.ecommerce.roguelike.ui;

import com.ecommerce.roguelike.engine.GameEngine;
import com.ecommerce.roguelike.model.Card;
import com.ecommerce.roguelike.model.Player;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.util.List;

/**
 * 游戏主界面
 * 
 * @author 电商运营游戏开发团队
 */
public class GameUI {
    
    private static final int WINDOW_WIDTH = 1400;
    private static final int WINDOW_HEIGHT = 900;
    
    private GameEngine gameEngine;
    private Stage primaryStage;
    
    // UI组件
    private VBox playerStatusBox;
    private VBox platformStatusBox;
    private HBox handCardsBox;
    private HBox selectedCardsBox;
    private TextArea gameLogArea;
    private Label roundLabel;
    private Label energyLabel;
    
    /**
     * 显示游戏界面
     */
    public void show(Stage primaryStage) {
        this.primaryStage = primaryStage;
        this.gameEngine = new GameEngine();
        
        // 创建根布局
        BorderPane root = new BorderPane();
        root.setBackground(new Background(new BackgroundFill(
            Color.web("#1a1a2e"),
            CornerRadii.EMPTY,
            null
        )));
        
        // 创建顶部状态栏
        HBox topBar = createTopBar();
        root.setTop(topBar);
        
        // 创建中央区域
        BorderPane centerPane = createCenterPane();
        root.setCenter(centerPane);
        
        // 创建场景
        Scene scene = new Scene(root, WINDOW_WIDTH, WINDOW_HEIGHT);
        
        // 设置舞台
        primaryStage.setTitle("电商运营黑盒算法Roguelike卡牌游戏");
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
        
        // 刷新界面
        refreshUI();
    }
    
    /**
     * 创建顶部状态栏
     */
    private HBox createTopBar() {
        HBox topBar = new HBox(20);
        topBar.setAlignment(Pos.CENTER_LEFT);
        topBar.setPadding(new Insets(15, 20, 15, 20));
        topBar.setBackground(new Background(new BackgroundFill(
            Color.web("#0f3460"),
            CornerRadii.EMPTY,
            null
        )));
        
        // 回合计数
        roundLabel = new Label();
        roundLabel.setFont(Font.font("Microsoft YaHei", FontWeight.BOLD, 18));
        roundLabel.setTextFill(Color.WHITE);
        
        // 能量显示
        energyLabel = new Label();
        energyLabel.setFont(Font.font("Microsoft YaHei", FontWeight.BOLD, 18));
        energyLabel.setTextFill(Color.web("#f1c40f"));
        
        // 按钮区域
        HBox buttonBox = new HBox(15);
        buttonBox.setAlignment(Pos.CENTER_RIGHT);
        HBox.setHgrow(buttonBox, Priority.ALWAYS);
        
        // 打出卡牌按钮
        Button playButton = createActionButton("打出卡牌", "#2ecc71");
        playButton.setOnAction(e -> playCards());
        
        // 结束回合按钮
        Button endTurnButton = createActionButton("结束回合", "#e94560");
        endTurnButton.setOnAction(e -> endTurn());
        
        // 游戏说明按钮
        Button helpButton = createActionButton("游戏说明", "#533483");
        helpButton.setOnAction(e -> showHelp());
        
        // 返回主菜单按钮
        Button menuButton = createActionButton("返回主菜单", "#34495e");
        menuButton.setOnAction(e -> returnToMenu());
        
        buttonBox.getChildren().addAll(playButton, endTurnButton, helpButton, menuButton);
        
        topBar.getChildren().addAll(roundLabel, energyLabel, buttonBox);
        
        return topBar;
    }
    
    /**
     * 创建操作按钮
     */
    private Button createActionButton(String text, String color) {
        Button button = new Button(text);
        button.setFont(Font.font("Microsoft YaHei", FontWeight.BOLD, 14));
        button.setTextFill(Color.WHITE);
        button.setPrefWidth(100);
        button.setPrefHeight(35);
        button.setStyle(
            "-fx-background-color: " + color + ";" +
            "-fx-background-radius: 10;" +
            "-fx-cursor: hand;"
        );
        
        // 悬停效果
        button.setOnMouseEntered(e -> {
            button.setStyle(
                "-fx-background-color: " + color + ";" +
                "-fx-background-radius: 10;" +
                "-fx-cursor: hand;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 5, 0, 0, 2);"
            );
        });
        
        button.setOnMouseExited(e -> {
            button.setStyle(
                "-fx-background-color: " + color + ";" +
                "-fx-background-radius: 10;" +
                "-fx-cursor: hand;"
            );
        });
        
        return button;
    }
    
    /**
     * 创建中央区域
     */
    private BorderPane createCenterPane() {
        BorderPane centerPane = new BorderPane();
        
        // 左侧状态面板
        VBox leftBox = createLeftStatusBox();
        leftBox.setPrefWidth(280);
        centerPane.setLeft(leftBox);
        
        // 右侧日志面板
        VBox rightBox = createRightLogBox();
        rightBox.setPrefWidth(350);
        centerPane.setRight(rightBox);
        
        // 中央卡牌区域
        VBox centerBox = createCenterCardBox();
        centerPane.setCenter(centerBox);
        
        return centerPane;
    }
    
    /**
     * 创建左侧状态面板
     */
    private VBox createLeftStatusBox() {
        VBox leftBox = new VBox(20);
        leftBox.setPadding(new Insets(20, 15, 20, 20));
        leftBox.setStyle("-fx-background-color: #16213e;");
        
        // 玩家状态
        playerStatusBox = createStatusSection("玩家状态", "#e94560");
        
        // 平台状态
        platformStatusBox = createStatusSection("平台状态", "#0f3460");
        
        leftBox.getChildren().addAll(playerStatusBox, platformStatusBox);
        
        return leftBox;
    }
    
    /**
     * 创建状态区域
     */
    private VBox createStatusSection(String title, String color) {
        VBox section = new VBox(10);
        section.setPadding(new Insets(15, 15, 15, 15));
        section.setStyle(
            "-fx-background-color: rgba(255,255,255,0.05);" +
            "-fx-background-radius: 10;"
        );
        
        Label titleLabel = new Label(title);
        titleLabel.setFont(Font.font("Microsoft YaHei", FontWeight.BOLD, 16));
        titleLabel.setTextFill(Color.web(color));
        
        section.getChildren().add(titleLabel);
        
        return section;
    }
    
    /**
     * 创建右侧日志面板
     */
    private VBox createRightLogBox() {
        VBox rightBox = new VBox(10);
        rightBox.setPadding(new Insets(20, 20, 20, 15));
        rightBox.setStyle("-fx-background-color: #16213e;");
        
        Label titleLabel = new Label("游戏日志");
        titleLabel.setFont(Font.font("Microsoft YaHei", FontWeight.BOLD, 16));
        titleLabel.setTextFill(Color.WHITE);
        
        gameLogArea = new TextArea();
        gameLogArea.setEditable(false);
        gameLogArea.setWrapText(true);
        gameLogArea.setPrefHeight(600);
        gameLogArea.setStyle(
            "-fx-background-color: #f8f9fa;" +
            "-fx-text-fill: #1a1a1a;" +
            "-fx-font-family: 'Microsoft YaHei';" +
            "-fx-font-size: 13px;"
        );
        
        rightBox.getChildren().addAll(titleLabel, gameLogArea);
        
        return rightBox;
    }
    
    /**
     * 创建中央卡牌区域
     */
    private VBox createCenterCardBox() {
        VBox centerBox = new VBox(20);
        centerBox.setPadding(new Insets(20, 15, 20, 15));
        
        // 选中的卡牌区域
        VBox selectedSection = new VBox(10);
        Label selectedLabel = new Label("已选择的卡牌（点击卡牌选择/取消）");
        selectedLabel.setFont(Font.font("Microsoft YaHei", FontWeight.BOLD, 14));
        selectedLabel.setTextFill(Color.web("#f1c40f"));
        
        selectedCardsBox = new HBox(15);
        selectedCardsBox.setAlignment(Pos.CENTER);
        selectedCardsBox.setMinHeight(180);
        selectedCardsBox.setStyle(
            "-fx-background-color: rgba(241,196,15,0.1);" +
            "-fx-background-radius: 10;" +
            "-fx-border-color: rgba(241,196,15,0.3);" +
            "-fx-border-radius: 10;" +
            "-fx-border-width: 2;"
        );
        
        selectedSection.getChildren().addAll(selectedLabel, selectedCardsBox);
        
        // 手牌区域
        VBox handSection = new VBox(10);
        Label handLabel = new Label("手牌");
        handLabel.setFont(Font.font("Microsoft YaHei", FontWeight.BOLD, 14));
        handLabel.setTextFill(Color.WHITE);
        
        handCardsBox = new HBox(15);
        handCardsBox.setAlignment(Pos.CENTER);
        handCardsBox.setMinHeight(250);
        handCardsBox.setStyle(
            "-fx-background-color: rgba(255,255,255,0.05);" +
            "-fx-background-radius: 10;"
        );
        
        handSection.getChildren().addAll(handLabel, handCardsBox);
        
        centerBox.getChildren().addAll(selectedSection, handSection);
        
        return centerBox;
    }
    
    /**
     * 刷新界面
     */
    private void refreshUI() {
        Player player = gameEngine.getPlayer();
        
        // 更新回合和能量
        roundLabel.setText("回合: " + gameEngine.getCurrentRound() + "/" + gameEngine.getMaxRounds());
        energyLabel.setText("能量: " + player.getEnergy() + "/" + player.getMaxEnergy());
        
        // 更新玩家状态
        updatePlayerStatus();
        
        // 更新平台状态
        updatePlatformStatus();
        
        // 更新卡牌显示
        updateCardsDisplay();
        
        // 更新日志
        updateGameLog();
        
        // 检查游戏结束
        checkGameOver();
    }
    
    /**
     * 更新玩家状态显示
     */
    private void updatePlayerStatus() {
        Player player = gameEngine.getPlayer();
        
        // 清除旧的状态显示（保留标题）
        if (playerStatusBox.getChildren().size() > 1) {
            playerStatusBox.getChildren().remove(1, playerStatusBox.getChildren().size());
        }
        
        // 资金
        addStatusLabel(playerStatusBox, "资金", "¥" + player.getMoney(), "#2ecc71");
        
        // 流量
        addStatusLabel(playerStatusBox, "当前流量", player.getCurrentFlow() + 
            " (目标: " + gameEngine.getTargetFlow() + ")", "#00d2ff");
        
        // 进度条
        double flowProgress = (double) player.getCurrentFlow() / gameEngine.getTargetFlow();
        flowProgress = Math.min(1.0, Math.max(0.0, flowProgress));
        ProgressBar flowBar = new ProgressBar(flowProgress);
        flowBar.setPrefWidth(200);
        flowBar.setStyle(
            "-fx-accent: " + (flowProgress >= 1 ? "#2ecc71" : "#00d2ff") + ";"
        );
        playerStatusBox.getChildren().add(flowBar);
        
        // 转化率
        addStatusLabel(playerStatusBox, "转化率", player.getConversionRate() + "%", "#9b59b6");
        
        // 店铺健康度
        addStatusLabel(playerStatusBox, "店铺健康度", player.getShopHealth() + "/100", 
            player.getShopHealth() > 50 ? "#2ecc71" : player.getShopHealth() > 20 ? "#f39c12" : "#e74c3c");
        
        // 风险暴露度
        addStatusLabel(playerStatusBox, "风险暴露度", player.getRiskExposure() + "/100",
            player.getRiskExposure() < 30 ? "#2ecc71" : player.getRiskExposure() < 60 ? "#f39c12" : "#e74c3c");
    }
    
    /**
     * 更新平台状态显示
     */
    private void updatePlatformStatus() {
        com.ecommerce.roguelike.model.PlatformState platform = gameEngine.getPlatform();
        com.ecommerce.roguelike.engine.AIRecommendationAI aiAI = gameEngine.getAiAI();
        
        // 清除旧的状态显示（保留标题）
        if (platformStatusBox.getChildren().size() > 1) {
            platformStatusBox.getChildren().remove(1, platformStatusBox.getChildren().size());
        }
        
        // 市场热度
        addStatusLabel(platformStatusBox, "市场热度", platform.getMarketHeat() + "/100", "#f39c12");
        
        // 审核强度
        addStatusLabel(platformStatusBox, "审核强度", platform.getAuditIntensity() + "/100", 
            platform.getAuditIntensity() < 50 ? "#2ecc71" : "#e74c3c");
        
        // AI情绪（黑盒提示）
        Label aiMoodLabel = new Label("平台态度: " + aiAI.getAIMood());
        aiMoodLabel.setFont(Font.font("Microsoft YaHei", 12));
        aiMoodLabel.setTextFill(Color.web("#e8e8e8"));
        aiMoodLabel.setWrapText(true);
        aiMoodLabel.setMaxWidth(200);
        platformStatusBox.getChildren().add(aiMoodLabel);
        
        // 热门关键词
        Label keywordsLabel = new Label("热门关键词:");
        keywordsLabel.setFont(Font.font("Microsoft YaHei", FontWeight.BOLD, 12));
        keywordsLabel.setTextFill(Color.web("#00d2ff"));
        platformStatusBox.getChildren().add(keywordsLabel);
        
        for (String keyword : platform.getTrendingKeywords()) {
            Label keywordLabel = new Label("  • " + keyword);
            keywordLabel.setFont(Font.font("Microsoft YaHei", 11));
            keywordLabel.setTextFill(Color.web("#f1c40f"));
            platformStatusBox.getChildren().add(keywordLabel);
        }
    }
    
    /**
     * 添加状态标签
     */
    private void addStatusLabel(VBox container, String label, String value, String color) {
        HBox statusRow = new HBox(10);
        statusRow.setAlignment(Pos.CENTER_LEFT);
        
        Label labelText = new Label(label + ":");
        labelText.setFont(Font.font("Microsoft YaHei", 12));
        labelText.setTextFill(Color.web("#e8e8e8"));
        
        Label valueText = new Label(value);
        valueText.setFont(Font.font("Microsoft YaHei", FontWeight.BOLD, 12));
        valueText.setTextFill(Color.web(color));
        
        statusRow.getChildren().addAll(labelText, valueText);
        container.getChildren().add(statusRow);
    }
    
    /**
     * 更新卡牌显示
     */
    private void updateCardsDisplay() {
        // 清除旧的卡牌显示
        handCardsBox.getChildren().clear();
        selectedCardsBox.getChildren().clear();
        
        List<Card> handCards = gameEngine.getHandCards();
        List<Card> selectedCards = gameEngine.getSelectedCards();
        
        // 显示手牌
        for (Card card : handCards) {
            if (!card.isUsed()) {
                VBox cardUI = createCardUI(card, selectedCards.contains(card));
                handCardsBox.getChildren().add(cardUI);
            }
        }
        
        // 显示选中的卡牌
        for (Card card : selectedCards) {
            VBox cardUI = createSmallCardUI(card);
            selectedCardsBox.getChildren().add(cardUI);
        }
        
        // 如果没有选中卡牌，显示提示
        if (selectedCards.isEmpty()) {
            Label hintLabel = new Label("点击上方手牌选择要打出的卡牌");
            hintLabel.setFont(Font.font("Microsoft YaHei", 14));
            hintLabel.setTextFill(Color.web("#888888"));
            selectedCardsBox.getChildren().add(hintLabel);
        }
    }
    
    /**
     * 创建卡牌UI
     */
    private VBox createCardUI(Card card, boolean isSelected) {
        VBox cardBox = new VBox(8);
        cardBox.setAlignment(Pos.TOP_CENTER);
        cardBox.setPadding(new Insets(10, 10, 10, 10));
        cardBox.setPrefWidth(140);
        cardBox.setMinHeight(220);
        
        // 选中状态样式
        String borderColor = isSelected ? "#f1c40f" : card.getColor();
        String bgColor = isSelected ? "rgba(241,196,15,0.2)" : "rgba(255,255,255,0.1)";
        
        cardBox.setStyle(
            "-fx-background-color: " + bgColor + ";" +
            "-fx-background-radius: 10;" +
            "-fx-border-color: " + borderColor + ";" +
            "-fx-border-radius: 10;" +
            "-fx-border-width: " + (isSelected ? "3" : "2") + ";" +
            "-fx-cursor: hand;"
        );
        
        // 卡牌名称
        Label nameLabel = new Label(card.getName());
        nameLabel.setFont(Font.font("Microsoft YaHei", FontWeight.BOLD, 13));
        nameLabel.setTextFill(Color.WHITE);
        nameLabel.setWrapText(true);
        nameLabel.setAlignment(Pos.CENTER);
        nameLabel.setMaxWidth(120);
        
        // 卡牌类型标签
        Label typeLabel = new Label(getCardTypeName(card.getType()));
        typeLabel.setFont(Font.font("Microsoft YaHei", 11));
        typeLabel.setTextFill(Color.web(card.getColor()));
        
        // 消耗（能量恢复卡牌显示0消耗）
        Label costLabel;
        if (card.getType() == com.ecommerce.roguelike.model.CardType.ENERGY_BOOST) {
            costLabel = new Label("消耗: 0 能量（免费）");
        } else {
            costLabel = new Label("消耗: " + card.getCost() + " 能量");
        }
        costLabel.setFont(Font.font("Microsoft YaHei", 11));
        costLabel.setTextFill(Color.web("#f1c40f"));
        
        // 能量恢复卡牌特殊显示
        if (card.getType() == com.ecommerce.roguelike.model.CardType.ENERGY_BOOST) {
            // 能量增益
            Label energyLabel = new Label("能量: +" + card.getEnergyGain());
            energyLabel.setFont(Font.font("Microsoft YaHei", FontWeight.BOLD, 12));
            energyLabel.setTextFill(Color.web("#ffd700"));
            
            // 说明
            Label noteLabel = new Label("可超过上限！");
            noteLabel.setFont(Font.font("Microsoft YaHei", 10));
            noteLabel.setTextFill(Color.web("#ff6b6b"));
            
            cardBox.getChildren().addAll(
                nameLabel, typeLabel, 
                new Separator(),
                costLabel, energyLabel, noteLabel
            );
        } else {
            // 普通卡牌显示
            // 流量增益
            Label flowLabel = new Label("流量: +" + card.getFlowGain());
            flowLabel.setFont(Font.font("Microsoft YaHei", 11));
            flowLabel.setTextFill(Color.web("#00d2ff"));
            
            // 转化率
            Label conversionLabel = new Label("转化率: +" + card.getConversionBoost() + "%");
            conversionLabel.setFont(Font.font("Microsoft YaHei", 11));
            conversionLabel.setTextFill(Color.web("#9b59b6"));
            
            // 风险等级
            String riskColor = card.getRiskLevel() < 30 ? "#2ecc71" : 
                              card.getRiskLevel() < 60 ? "#f39c12" : "#e74c3c";
            Label riskLabel = new Label("风险: " + card.getRiskLevel() + "/100");
            riskLabel.setFont(Font.font("Microsoft YaHei", 11));
            riskLabel.setTextFill(Color.web(riskColor));
            
            cardBox.getChildren().addAll(
                nameLabel, typeLabel, 
                new Separator(),
                costLabel, flowLabel, conversionLabel, riskLabel
            );
        }
        
        // 点击事件
        cardBox.setOnMouseClicked(e -> {
            gameEngine.selectCard(card);
            refreshUI();
        });
        
        return cardBox;
    }
    
    /**
     * 创建小型卡牌UI（用于选中区域）
     */
    private VBox createSmallCardUI(Card card) {
        VBox cardBox = new VBox(5);
        cardBox.setAlignment(Pos.CENTER);
        cardBox.setPadding(new Insets(8, 8, 8, 8));
        cardBox.setPrefWidth(100);
        cardBox.setMinHeight(130);
        
        cardBox.setStyle(
            "-fx-background-color: rgba(241,196,15,0.2);" +
            "-fx-background-radius: 8;" +
            "-fx-border-color: #f1c40f;" +
            "-fx-border-radius: 8;" +
            "-fx-border-width: 2;"
        );
        
        Label nameLabel = new Label(card.getName());
        nameLabel.setFont(Font.font("Microsoft YaHei", FontWeight.BOLD, 11));
        nameLabel.setTextFill(Color.WHITE);
        nameLabel.setWrapText(true);
        nameLabel.setAlignment(Pos.CENTER);
        nameLabel.setMaxWidth(80);
        
        Label costLabel;
        if (card.getType() == com.ecommerce.roguelike.model.CardType.ENERGY_BOOST) {
            costLabel = new Label("消耗: 0（免费）");
        } else {
            costLabel = new Label("消耗: " + card.getCost());
        }
        costLabel.setFont(Font.font("Microsoft YaHei", 10));
        costLabel.setTextFill(Color.web("#f1c40f"));
        
        if (card.getType() == com.ecommerce.roguelike.model.CardType.ENERGY_BOOST) {
            Label energyLabel = new Label("能量: +" + card.getEnergyGain());
            energyLabel.setFont(Font.font("Microsoft YaHei", 10));
            energyLabel.setTextFill(Color.web("#ffd700"));
            cardBox.getChildren().addAll(nameLabel, costLabel, energyLabel);
        } else {
            Label flowLabel = new Label("流量: +" + card.getFlowGain());
            flowLabel.setFont(Font.font("Microsoft YaHei", 10));
            flowLabel.setTextFill(Color.web("#00d2ff"));
            cardBox.getChildren().addAll(nameLabel, costLabel, flowLabel);
        }
        
        return cardBox;
    }
    
    /**
     * 获取卡牌类型名称
     */
    private String getCardTypeName(com.ecommerce.roguelike.model.CardType type) {
        switch (type) {
            case VISUAL_MARKETING:
                return "视觉营销";
            case SEO_KEYWORD:
                return "SEO关键词";
            case AB_TEST:
                return "A/B测试";
            case EXTREME_MAIN_IMAGE:
                return "极致主图";
            case TRAIN:
                return "直通车";
            case LIVE_STREAM:
                return "直播带货";
            case COUPON:
                return "优惠券";
            case FAN_OPERATION:
                return "粉丝运营";
            case ENERGY_BOOST:
                return "能量恢复";
            default:
                return "未知";
        }
    }
    
    /**
     * 更新游戏日志
     */
    private void updateGameLog() {
        StringBuilder logText = new StringBuilder();
        for (String log : gameEngine.getGameLog()) {
            logText.append(log).append("\n\n");
        }
        gameLogArea.setText(logText.toString());
        
        // 滚动到底部
        gameLogArea.setScrollTop(Double.MAX_VALUE);
    }
    
    /**
     * 打出卡牌
     */
    private void playCards() {
        if (gameEngine.isGameOver()) {
            showGameOverDialog();
            return;
        }
        
        if (gameEngine.getSelectedCards().isEmpty()) {
            showAlert("提示", "请先选择要打出的卡牌！", Alert.AlertType.INFORMATION);
            return;
        }
        
        gameEngine.executeSelectedCards();
        refreshUI();
    }
    
    /**
     * 结束回合
     */
    private void endTurn() {
        if (gameEngine.isGameOver()) {
            showGameOverDialog();
            return;
        }
        
        gameEngine.endTurn();
        refreshUI();
    }
    
    /**
     * 检查游戏结束
     */
    private void checkGameOver() {
        if (gameEngine.isGameOver()) {
            showGameOverDialog();
        }
    }
    
    /**
     * 显示游戏结束对话框
     */
    private void showGameOverDialog() {
        String title = gameEngine.isVictory() ? "恭喜！爆单成功！" : "游戏结束";
        String message = gameEngine.isVictory() 
            ? "你成功在第" + gameEngine.getCurrentRound() + "回合达成了" + gameEngine.getTargetFlow() + "流量爆单！\n最终资金: ¥" + gameEngine.getPlayer().getMoney()
            : "未能达成爆单目标。\n最终流量: " + gameEngine.getPlayer().getCurrentFlow() + " / 目标: " + gameEngine.getTargetFlow();
        
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle(title);
        alert.setHeaderText(message);
        alert.setContentText("是否重新开始游戏？");
        
        ButtonType yesButton = new ButtonType("重新开始");
        ButtonType noButton = new ButtonType("返回主菜单");
        alert.getButtonTypes().setAll(yesButton, noButton);
        
        alert.showAndWait().ifPresent(result -> {
            if (result == yesButton) {
                gameEngine.restartGame();
                refreshUI();
            } else {
                returnToMenu();
            }
        });
    }
    
    /**
     * 显示提示框
     */
    private void showAlert(String title, String message, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    /**
     * 显示游戏说明
     */
    private void showHelp() {
        // 创建帮助窗口
        Stage helpStage = new Stage();
        helpStage.setTitle("游戏说明");
        
        VBox helpBox = new VBox(20);
        helpBox.setAlignment(Pos.TOP_CENTER);
        helpBox.setPadding(new Insets(30, 30, 30, 30));
        helpBox.setBackground(new Background(new BackgroundFill(
            Color.web("#1a1a2e"),
            CornerRadii.EMPTY,
            null
        )));
        
        // 标题
        Label titleLabel = new Label("游戏说明");
        titleLabel.setFont(Font.font("Microsoft YaHei", FontWeight.BOLD, 28));
        titleLabel.setTextFill(Color.web("#e94560"));
        
        // 游戏目标
        Label goalTitle = new Label("【游戏目标】");
        goalTitle.setFont(Font.font("Microsoft YaHei", FontWeight.BOLD, 18));
        goalTitle.setTextFill(Color.web("#00d2ff"));
        
        Label goalText = new Label(
            "在20回合内达成5000流量爆单！\n" +
            "同时要避免被平台封店。"
        );
        goalText.setFont(Font.font("Microsoft YaHei", 14));
        goalText.setTextFill(Color.web("#e8e8e8"));
        
        // 卡牌类型
        Label cardTitle = new Label("【卡牌类型】");
        cardTitle.setFont(Font.font("Microsoft YaHei", FontWeight.BOLD, 18));
        cardTitle.setTextFill(Color.web("#00d2ff"));
        
        Label cardText = new Label(
            "🔴 视觉营销素材 - 吸引用户点击\n" +
            "🔵 SEO关键词 - 优化搜索排名\n" +
            "🟢 A/B测试 - 探测趋势，降低风险\n" +
            "🟣 极致主图 - 高风险高回报，快速截流\n" +
            "🟠 直通车 - 付费获取流量\n" +
            "🟡 直播带货 - 通过直播获取流量\n" +
            "🔷 优惠券 - 提高转化率\n" +
            "⬜ 粉丝运营 - 维护老客户\n" +
            "🟨 能量恢复 - 0消耗，增加能量（可超过上限）"
        );
        cardText.setFont(Font.font("Microsoft YaHei", 14));
        cardText.setTextFill(Color.web("#e8e8e8"));
        
        // 连招系统
        Label comboTitle = new Label("【连招系统】");
        comboTitle.setFont(Font.font("Microsoft YaHei", FontWeight.BOLD, 18));
        comboTitle.setTextFill(Color.web("#00d2ff"));
        
        Label comboText = new Label(
            "科学营销连招：A/B测试 + 营销手段 → 效果+50%，风险-30%\n" +
            "暴力截流连招：极致主图 + 付费推广 → 流量+150%，风险+50%\n" +
            "私域转化连招：优惠券 + 粉丝运营 → 转化率+100%\n" +
            "全域营销连招：A/B测试 + SEO + 视觉营销 → 全面提升"
        );
        comboText.setFont(Font.font("Microsoft YaHei", 14));
        comboText.setTextFill(Color.web("#e8e8e8"));
        
        // 能量系统说明
        Label energyTitle = new Label("【能量系统】");
        energyTitle.setFont(Font.font("Microsoft YaHei", FontWeight.BOLD, 18));
        energyTitle.setTextFill(Color.web("#00d2ff"));
        
        Label energyText = new Label(
            "初始能量上限：5点\n" +
            "每回合自动恢复到上限（不低于当前值）\n" +
            "能量恢复卡牌：0消耗，增加2-6点能量，可超过上限！"
        );
        energyText.setFont(Font.font("Microsoft YaHei", 14));
        energyText.setTextFill(Color.web("#ffd700"));
        
        // 提示
        Label tipTitle = new Label("【游戏提示】");
        tipTitle.setFont(Font.font("Microsoft YaHei", FontWeight.BOLD, 18));
        tipTitle.setTextFill(Color.web("#00d2ff"));
        
        Label tipText = new Label(
            "1. 合理使用连招可以最大化收益\n" +
            "2. 持续使用高风险卡牌会增加被平台惩罚的概率\n" +
            "3. A/B测试可以帮助你探测平台趋势\n" +
            "4. 能量恢复卡牌可以让你打出更多连招！\n" +
            "5. 注意平衡风险和收益，在被封店和爆单之间寻找极限平衡！"
        );
        tipText.setFont(Font.font("Microsoft YaHei", 14));
        tipText.setTextFill(Color.web("#e94560"));
        
        // 关闭按钮
        Button closeButton = new Button("关闭");
        closeButton.setFont(Font.font("Microsoft YaHei", 16));
        closeButton.setPrefWidth(120);
        closeButton.setPrefHeight(40);
        closeButton.setStyle(
            "-fx-background-color: #0f3460;" +
            "-fx-background-radius: 20;" +
            "-fx-text-fill: white;" +
            "-fx-cursor: hand;"
        );
        closeButton.setOnAction(e -> helpStage.close());
        
        helpBox.getChildren().addAll(
            titleLabel,
            goalTitle, goalText,
            cardTitle, cardText,
            comboTitle, comboText,
            energyTitle, energyText,
            tipTitle, tipText,
            closeButton
        );
        
        Scene scene = new Scene(helpBox, 720, 720);
        helpStage.setScene(scene);
        helpStage.setResizable(false);
        helpStage.show();
    }
    
    /**
     * 返回主菜单
     */
    private void returnToMenu() {
        MainMenuUI mainMenu = new MainMenuUI();
        mainMenu.show(primaryStage);
    }
}