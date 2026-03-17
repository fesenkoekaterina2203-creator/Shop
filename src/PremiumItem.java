public class PremiumItem extends ShopItem implements Deliverable{
    public PremiumItem(String name, int basePrice) {
        super(name, basePrice);
    }
    @Override
    public String getInfo(){
        return name +" +10% ";
    }
    @Override
    public double getDiscountedPrice() {
        double b= basePrice*0.1+basePrice;
        return b;
    }
    @Override
    public String getDeliveryInfo() {
        return "Экспресс";
    }
}
