package shop.service;

import shop.discount.DiscountStrategy;
import shop.model.Order;
import shop.model.Shippable;

public class OrderCalculator {
    private long ratePerKg;
    private int goldPercent;

    public OrderCalculator(long ratePerKg) {
        this.ratePerKg = ratePerKg;
    }

    public Bill calculate(Order order, DiscountStrategy discountStrategy) {
        // [R1] Menghitung Total Order
        long subtotal = 0;
        for (Order.Line line : order.lines()) {
            subtotal += line.total();
        }
        // [R2] Menghitung Diskon
        long discount = discountStrategy.discountFor(subtotal);
        // [R3] Menghitung berat pesanan
        int grams = 0;
        for (Order.Line line : order.lines()) {
            if (line.product() instanceof Shippable) {
                Shippable shippable = (Shippable) line.product();
                grams += shippable.getWeightGram() * line.qty();
            }
        }
        // [R4] Perhitungan ongkir dan total harga final
        long shipping = grams == 0 ? 0 : ((grams + 999) / 1000) * ratePerKg;
        long total = subtotal - discount + shipping;

        return new Bill(subtotal, discount, shipping, total);
    }
}
