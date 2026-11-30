class Cashier {
    int n;
    double discount;
    Map<Integer, Integer> items = new HashMap<>();
    int cnt = 0;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        for (int i = 0; i < products.length; i++) {
            items.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        cnt++;
        double total = 0;

        for (int i = 0; i < product.length; i++) {
            total += (items.get(product[i]) * amount[i]);
        }

        if (cnt % n == 0) {
            // discount
            total = total * ((100.0 - discount) / 100.0);
        }
        return total;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */