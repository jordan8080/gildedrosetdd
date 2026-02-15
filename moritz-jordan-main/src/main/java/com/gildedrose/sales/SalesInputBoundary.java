package com.gildedrose.sales;

public interface SalesInputBoundary {
    void sellItem(SellItemRequest request) throws Exception;
    void displayBalance();
}