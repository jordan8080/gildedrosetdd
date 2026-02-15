package com.gildedrose.sales;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class SellItemRequest {
    public final String type;
    public final int quality;
}
