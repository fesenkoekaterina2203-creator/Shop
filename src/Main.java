import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class Main {
    public static void main(String[] args) {
        System.out.println("Вывод артикулов:");
        HashSet<String> артикулы = new HashSet<>();
        артикулы.add("ABC001");
        артикулы.add("BEER123");
        артикулы.add("CAVIAR99");
        артикулы.add("ABC001");
        System.out.println("Уникальных артикулов: " + артикулы.size());  // 3!
        System.out.println("Артикулы: " + артикулы);
        System.out.println();
        ArrayList<ShopItem> магазин = new ArrayList<>();
        System.out.println("Вывод списка:");
        магазин.add(new RegularItem("Молоко", 100));
        магазин.add(new SaleItem("Пиво", 200));
        магазин.add(new PremiumItem("Икра", 1000));
        for(ShopItem товар : магазин) {
            товар.show();  // ← используем твой метод!
        }
        System.out.println();
        System.out.println("Вывод доставки:");
        HashMap<String, ShopItem> каталог = new HashMap<>();
        каталог.put("ABC001",new RegularItem("Молоко", 100));
        каталог.put("BEER123",new SaleItem("Пиво", 200));
        каталог.put("CAVIAR99", new PremiumItem("Икра", 1000));
        for(ShopItem item : магазин) {
            item.show();
            if(item instanceof Deliverable) {
                Deliverable доставка = (Deliverable) item;
                System.out.println(доставка.getDeliveryInfo());
            }
            System.out.println();
        }
        System.out.println("Вывод корзины:");
        ArrayList<CartItem> корзина = new ArrayList<>();
        корзина.add(new CartItem(каталог.get("ABC001"), 2));
        корзина.add(new CartItem(каталог.get("BEER123"), 1));
        корзина.add(new CartItem(каталог.get("CAVIAR99"), 2));
        double итог = 0;
        for(CartItem позиция : корзина) {
            System.out.println(позиция.товар.getInfo() + " x" + позиция.количество +
                    " = " + позиция.total() + "₽");
            итог += позиция.total();
        }
        System.out.println("ИТОГ: " + итог + "₽");

    }
}