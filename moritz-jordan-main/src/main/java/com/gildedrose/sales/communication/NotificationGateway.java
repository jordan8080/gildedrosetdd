package com.gildedrose.sales.communication;

public interface NotificationGateway {
    void sendNotification(String message) throws InterruptedException;
}