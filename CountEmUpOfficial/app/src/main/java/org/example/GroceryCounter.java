package org.example;


 class GroceryCounter {
    private int price_value = 0;
    private int overflows = 0;

    public void tens() {
        price_value += 1000;

        if (price_value >= 10000) {
            price_value = 0;
            overflows++;
        }
    }

    public void ones() {
        price_value += 100;

        if (price_value >= 10000) {
            price_value = 0;
            overflows++;
        }
    }

    public void tenths() {
        price_value += 10;

        if (price_value >= 10000) {
            price_value = 0;
            overflows++;
        }
    }

    public void hundredths() {
        price_value += 1;

        if (price_value >= 10000) {
            price_value = 0;
            overflows++;
        }
    }

    public void clear() {
        price_value = 0;
        overflows = 0;
    }

    public double return_price() {
        double price_value_double = price_value / 100.0;
        return price_value_double;
    }

    public int return_overflows() {
        return overflows;
    }
}
