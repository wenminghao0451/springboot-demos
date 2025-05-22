package com.xs.smc.enums;

public enum OrderEvent {
    CONFIRM,      // 餐厅接单
    PREPARE,      // 开始制作
    DELIVER,      // 交给骑手配送
    COMPLETE,     // 派送完成
    CANCEL        // 取消订单
}