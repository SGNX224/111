package com.itheima.game;

import java.awt.*;

/**
 * 游戏配置类
 */
public class GameConfig {
    // 窗口配置
    public static final int WINDOW_WIDTH = 600;
    public static final int WINDOW_HEIGHT = 600;
    public static final String WINDOW_TITLE = "Snake Game";

    // 网格配置
    public static final int GRID_SIZE = 15;
    public static final int GRID_COUNT = 40;
    public static final int BOARD_SIZE = GRID_SIZE * GRID_COUNT;

    // 游戏配置
    public static final int INIT_SNAKE_LENGTH = 3;
    public static final int MOVE_DELAY = 150;
    public static final int SCORE_PER_FOOD = 10;

    // 防护道具配置
    public static final int SHIELD_DURATION = 5000;           // 无敌持续时间(毫秒)
    public static final int SHIELD_APPEAR_INTERVAL = 10000;   // 道具生成间隔(毫秒)
    public static final Color SHIELD_COLOR = Color.CYAN;
    public static final int SHIELD_SIZE = GRID_SIZE - 2;

    // Boss 配置
    public static final int BOSS_SPAWN_SCORE = 50;            // Boss 出现所需分数

    // 颜色配置
    public static final Color GRID_COLOR = Color.DARK_GRAY;
    public static final Color BACKGROUND_COLOR = Color.BLACK;
    public static final Color SNAKE_HEAD_COLOR = Color.GREEN;
    public static final Color SNAKE_BODY_COLOR = new Color(0, 150, 0);
    public static final Color FOOD_COLOR = Color.RED;
    public static final Color TEXT_COLOR = Color.WHITE;
    public static final Color PAUSE_COLOR = Color.YELLOW;
    public static final Color GAME_OVER_COLOR = Color.RED;
}