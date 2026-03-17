public class RegularItem extends ShopItem implements Deliverable {
    public RegularItem(String name, int basePrice) {
        super(name, basePrice);
    }
    @Override
    public String getInfo(){
        return name +" обычный";
    }
    @Override
    public double getDiscountedPrice(){
        return basePrice;
    }
    @Override
    public String getDeliveryInfo() {
        return "Доставка: курьер за 2ч";
    }
}
