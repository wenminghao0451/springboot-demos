package com.xs.smc.enums;

public enum OrderStatus {
    PENDING_CONFIRM,  // 待接单
    CONFIRMED,        // 已接单
    PREPARING,        // 制作中
    DELIVERING,       // 配送中
    COMPLETED,        // 已完成
    CANCELLED         // 已取消
}