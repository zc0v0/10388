package com.ecommerce.roguelike;

import com.ecommerce.roguelike.ui.MainMenuUI;
import javafx.application.Application;
import javafx.stage.Stage;

/**
 * 电商运营黑盒算法Roguelike卡牌游戏主入口
 * 
 * @author 电商运营游戏开发团队
 * @version 1.0.0
 */
public class Main extends Application {

    /**
     * JavaFX应用程序启动方法
     * 
     * @param primaryStage 主舞台
     */
    @Override
    public void start(Stage primaryStage) {
        try {
            // 创建并显示主菜单
            MainMenuUI mainMenu = new MainMenuUI();
            mainMenu.show(primaryStage);
            
            System.out.println("游戏启动成功！");
        } catch (Exception e) {
            System.err.println("游戏启动失败: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * 主方法 - 程序入口
     * 
     * @param args 命令行参数
     */
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  电商运营黑盒算法Roguelike卡牌游戏");
        System.out.println("  版本: 1.0.0");
        System.out.println("========================================");
        System.out.println("正在启动游戏...");
        
        launch(args);
    }
}