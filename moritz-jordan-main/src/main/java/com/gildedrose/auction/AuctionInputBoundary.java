package com.gildedrose.auction;

public interface AuctionInputBoundary {
    void startAuction(String itemType, int itemQuality, float startingBid) throws Exception;
    void placeBid(String itemType, int itemQuality, float amount) throws Exception;
}
