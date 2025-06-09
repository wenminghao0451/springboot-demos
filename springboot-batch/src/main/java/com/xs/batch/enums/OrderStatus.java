package com.xs.batch.enums;

public enum OrderStatus {
    CREATED,      // 已创建，待支付
    PAID,         // 已支付，待发货
    SHIPPED,      // 已发货，待收货
    DELIVERED,    // 已收货/已签收
    CANCELLED,    // 已取消
    CLOSED,       // 已关闭（超时未支付或人为关闭）
    RETURNED,     // 已退货
    REFUNDED      // 已退款
}