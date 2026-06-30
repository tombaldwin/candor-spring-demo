package com.shop.domain;
import javax.persistence.Table;

@Table(name = "orders")
public class Order {
    public final String sku;
    public Order(String sku) { this.sku = sku; }

    // Looks like pure business logic — price the order in the customer's currency.
    public double priceGBP() { return 9.99 * FxRates.gbpPer("USD"); }   // hop 1
}
