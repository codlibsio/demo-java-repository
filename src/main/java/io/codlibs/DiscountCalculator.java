package io.codlibs;

public class DiscountCalculator {

    public double calculateDiscount(double price, double discountPercent) {
        if (discountPercent > 100) {
            return price;
        }
        return price - (price * discountPercent / 100);
    }

    public static void main(String[] args) {
        DiscountCalculator dc = new DiscountCalculator();
        System.out.println(dc.calculateDiscount(1000, 33.3333));
    }
}
