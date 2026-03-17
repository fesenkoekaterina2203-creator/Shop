abstract class ShopItem {
    protected String name;
    protected int basePrice;

    public ShopItem(String name, int basePrice) {
        this.name = name;
        this.basePrice = basePrice;
    }
    public int getBasePrice() {
        return basePrice;
    }
    public String getName() {
        return name;
    }

    public  abstract String getInfo();
    public abstract double getDiscountedPrice();

    public void show(){
        System.out.println(getInfo() + " = " + getDiscountedPrice() + "₽");
    }

    }





