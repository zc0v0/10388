package com.ecommerce.roguelike.ui;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

/**
 * 主菜单界面
 * 
 * @author 电商运营游戏开发团队
 */
public class MainMenuUI {
    
    private static final int WINDOW_WIDTH = 1200;
    private static final int WINDOW_HEIGHT = 800;
    
    /**
     * 显示主菜单
     * @param primaryStage 主舞台
     */
    public void show(Stage primaryStage) {
        // 创建根布局
        BorderPane root = new BorderPane();
        
        // 设置背景
        Background background = createBackground();
        root.setBackground(background);
        
        // 创建标题
        VBox titleBox = createTitleBox();
        root.setTop(titleBox);
        
        // 创建按钮区域
        VBox buttonBox = createButtonBox(primaryStage);
        root.setCenter(buttonBox);
        
        // 创建底部说明
        VBox infoBox = createInfoBox();
        root.setBottom(infoBox);
        
        // 创建场景
        Scene scene = new Scene(root, WINDOW_WIDTH, WINDOW_HEIGHT);
        
        // 设置舞台
        primaryStage.setTitle("电商运营黑盒算法Roguelike卡牌游戏");
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
    }
    
    /**
     * 创建背景
     */
    private Background createBackground() {
        // 创建渐变背景
        BackgroundFill backgroundFill = new BackgroundFill(
            Color.web("#1a1a2e"),
            CornerRadii.EMPTY,
            null
        );
        return new Background(backgroundFill);
    }
    
    /**
     * 创建标题区域
     */
    private VBox createTitleBox() {
        VBox titleBox = new VBox(20);
        titleBox.setAlignment(Pos.CENTER);
        titleBox.setPadding(new javafx.geometry.Insets(60, 0, 0, 0));
        
        // 主标题
        Label titleLabel = new Label("电商运营");
        titleLabel.setFont(Font.font("Microsoft YaHei", FontWeight.BOLD, 48));
        titleLabel.setTextFill(Color.web("#e94560"));
        
        Label subtitleLabel = new Label("黑盒算法Roguelike卡牌游戏");
        subtitleLabel.setFont(Font.font("Microsoft YaHei", FontWeight.BOLD, 36));
        subtitleLabel.setTextFill(Color.web("#0f3460"));
        
        // 游戏描述
        Label descriptionLabel = new Label(
            "在不断变化的平台流量池中打出连招，用\"A/B测试\"探测趋势，再打出\"极致主图\"截流。\n" +
            "难点在于平台的\"推荐算法\"会根据你的打法动态调整惩罚机制，\n" +
            "你要在被封店和爆单之间寻找极限平衡！"
        );
        descriptionLabel.setFont(Font.font("Microsoft YaHei", 14));
        descriptionLabel.setTextFill(Color.web("#dcdcdc"));
        descriptionLabel.setAlignment(Pos.CENTER);
        descriptionLabel.setWrapText(true);
        descriptionLabel.setMaxWidth(800);
        
        titleBox.getChildren().addAll(titleLabel, subtitleLabel, descriptionLabel);
        
        return titleBox;
    }
    
    /**
     * 创建按钮区域
     */
    private VBox createButtonBox(Stage primaryStage) {
        VBox buttonBox = new VBox(30);
        buttonBox.setAlignment(Pos.CENTER);
        
        // 开始游戏按钮
        Button startButton = createMenuButton("开始游戏", "#e94560");
        startButton.setOnAction(e -> startGame(primaryStage));
        
        // 游戏说明按钮
        Button helpButton = createMenuButton("游戏说明", "#0f3460");
        helpButton.setOnAction(e -> showHelp());
        
        // 退出游戏按钮
        Button exitButton = createMenuButton("退出游戏", "#533483");
        exitButton.setOnAction(e -> primaryStage.close());
        
        buttonBox.getChildren().addAll(startButton, helpButton, exitButton);
        
        return buttonBox;
    }
    
    /**
     * 创建菜单按钮
     */
    private Button createMenuButton(String text, String color) {
        Button button = new Button(text);
        button.setFont(Font.font("Microsoft YaHei", FontWeight.BOLD, 20));
        button.setTextFill(Color.WHITE);
        button.setPrefWidth(250);
        button.setPrefHeight(60);
        button.setStyle(
            "-fx-background-color: " + color + ";" +
            "-fx-background-radius: 30;" +
            "-fx-cursor: hand;"
        );
        
        // 悬停效果
        button.setOnMouseEntered(e -> {
            button.setStyle(
                "-fx-background-color: " + color + ";" +
                "-fx-background-radius: 30;" +
                "-fx-cursor: hand;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 10, 0, 0, 5);"
            );
        });
        
        button.setOnMouseExited(e -> {
            button.setStyle(
                "-fx-background-color: " + color + ";" +
                "-fx-background-radius: 30;" +
                "-fx-cursor: hand;"
            );
        });
        
        return button;
    }
    
    /**
     * 创建底部信息区域
     */
    private VBox createInfoBox() {
        VBox infoBox = new VBox(10);
        infoBox.setAlignment(Pos.CENTER);
        infoBox.setPadding(new javafx.geometry.Insets(0, 0, 30, 0));
        
        Label versionLabel = new Label("版本 1.0.0");
        versionLabel.setFont(Font.font("Microsoft YaHei", 12));
        versionLabel.setTextFill(Color.web("#888888"));
        
        Label hintLabel = new Label("提示：合理使用卡牌连招，在风险和收益间寻找平衡！");
        hintLabel.setFont(Font.font("Microsoft YaHei", 12));
        hintLabel.setTextFill(Color.web("#e94560"));
        
        infoBox.getChildren().addAll(versionLabel, hintLabel);
        
        return infoBox;
    }
    
    /**
     * 开始游戏
     */
    private void startGame(Stage primaryStage) {
        GameUI gameUI = new GameUI();
        gameUI.show(primaryStage);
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
        helpBox.setPadding(new javafx.geometry.Insets(30, 30, 30, 30));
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
        goalTitle.setTextFill(Color.web("#0f3460"));
        
        Label goalText = new Label(
            "在20回合内达成5000流量爆单！\n" +
            "同时要避免被平台封店。"
        );
        goalText.setFont(Font.font("Microsoft YaHei", 14));
        goalText.setTextFill(Color.web("#dcdcdc"));
        
        // 卡牌类型
        Label cardTitle = new Label("【卡牌类型】");
        cardTitle.setFont(Font.font("Microsoft YaHei", FontWeight.BOLD, 18));
        cardTitle.setTextFill(Color.web("#0f3460"));
        
        Label cardText = new Label(
            "🔴 视觉营销素材 - 吸引用户点击\n" +
            "🔵 SEO关键词 - 优化搜索排名\n" +
            "🟢 A/B测试 - 探测趋势，降低风险\n" +
            "🟣 极致主图 - 高风险高回报，快速截流\n" +
            "🟠 直通车 - 付费获取流量\n" +
            "🟡 直播带货 - 通过直播获取流量\n" +
            "🔷 优惠券 - 提高转化率\n" +
            "⬜ 粉丝运营 - 维护老客户"
        );
        cardText.setFont(Font.font("Microsoft YaHei", 14));
        cardText.setTextFill(Color.web("#dcdcdc"));
        
        // 连招系统
        Label comboTitle = new Label("【连招系统】");
        comboTitle.setFont(Font.font("Microsoft YaHei", FontWeight.BOLD, 18));
        comboTitle.setTextFill(Color.web("#0f3460"));
        
        Label comboText = new Label(
            "科学营销连招：A/B测试 + 营销手段 → 效果+50%，风险-30%\n" +
            "暴力截流连招：极致主图 + 付费推广 → 流量+150%，风险+50%\n" +
            "私域转化连招：优惠券 + 粉丝运营 → 转化率+100%\n" +
            "全域营销连招：A/B测试 + SEO + 视觉营销 → 全面提升"
        );
        comboText.setFont(Font.font("Microsoft YaHei", 14));
        comboText.setTextFill(Color.web("#dcdcdc"));
        
        // 提示
        Label tipTitle = new Label("【游戏提示】");
        tipTitle.setFont(Font.font("Microsoft YaHei", FontWeight.BOLD, 18));
        tipTitle.setTextFill(Color.web("#0f3460"));
        
        Label tipText = new Label(
            "1. 合理使用连招可以最大化收益\n" +
            "2. 持续使用高风险卡牌会增加被平台惩罚的概率\n" +
            "3. A/B测试可以帮助你探测平台趋势\n" +
            "4. 注意平衡风险和收益，在被封店和爆单之间寻找极限平衡！"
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
            tipTitle, tipText,
            closeButton
        );
        
        Scene scene = new Scene(helpBox, 700, 650);
        helpStage.setScene(scene);
        helpStage.setResizable(false);
        helpStage.show();
    }
}