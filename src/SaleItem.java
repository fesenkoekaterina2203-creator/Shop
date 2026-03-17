public class SaleItem extends ShopItem implements Deliverable{
    public SaleItem(String name, int basePrice) {
        super(name, basePrice);
    }

    @Override
    public String getInfo() {
        return name + " 20 скидка % ";
    }

    @Override
    public double getDiscountedPrice() {
        return basePrice*0.8;
        }
    @Override
    public String getDeliveryInfo() {
        return "Самовывоз";
    }
    }

