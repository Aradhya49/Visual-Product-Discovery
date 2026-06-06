package com.visualshop.config;

public final class AppConfig {
    private AppConfig() {
    }

    public static final String CSV_PATH = "artifacts/metadata.csv";
    public static final String DB_URL = "jdbc:mysql://localhost:3306/visual_shop";
    public static final String DB_USER = "db_user";
    public static final String DB_PASSWORD = "DB_PASSWORD";
    public static final double TAX_RATE = 0.08;
}
