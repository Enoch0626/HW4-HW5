package HW5;

import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;

public class UtilExample {
    public static void main(String[] args) {
        // 使用 java.util.ArrayList 來儲存動態字串列表
        ArrayList<String> shoppingList = new ArrayList<String>();

        shoppingList.add("蘋果");
        shoppingList.add("牛奶");
        shoppingList.add("麵包");

        // 使用 java.util.Date 取得當前時間
        Date now = new Date();
        System.out.println("目前的購物清單 (" + now + "):");

        // 使用 Iterator 走訪集合 (也是 java.util 的一部分)
        Iterator<String> it = shoppingList.iterator();
        while (it.hasNext()) {
            System.out.println("- " + it.next());
        }
    }
}
