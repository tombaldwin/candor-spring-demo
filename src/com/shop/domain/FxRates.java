package com.shop.domain;

class FxRates {
    static double gbpPer(String ccy) { return Quote.fetch(ccy); }       // hop 2
}
