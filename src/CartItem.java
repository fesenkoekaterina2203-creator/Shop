public class CartItem {
    ShopItem товар;
    int количество;

    public CartItem(ShopItem товар, int количество) {
        this.товар = товар;
        this.количество = количество;
    }

   public double total() {
        return товар.getDiscountedPrice() * количество;
    }
}

