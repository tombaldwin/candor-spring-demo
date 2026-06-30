package com.shop.domain;

class Quote {
    static double fetch(String ccy) {                                   // hop 3 — the I/O hiding in the domain
        try {
            new java.net.URL("https://fx.example.com/rate?ccy=" + ccy).openConnection().getInputStream();
        } catch (Exception e) { /* ignore */ }
        return 0.79;
    }
}
