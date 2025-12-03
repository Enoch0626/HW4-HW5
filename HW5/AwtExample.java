package HW5;

import java.awt.Frame;
import java.awt.Label;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class AwtExample {
    public static void main(String[] args) {
        // 使用 java.awt.Frame 建立一個視窗
        Frame f = new Frame("AWT 範例視窗");

        // 設定視窗大小
        f.setSize(300, 200);

        // 使用 java.awt.Label 加入文字標籤
        Label label = new Label("哈囉！這是一個 AWT 視窗", Label.CENTER);
        f.add(label);

        // 使用 java.awt.event 來處理視窗關閉事件
        // 這裡使用了匿名內部類別來實作 WindowListener
        f.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.out.println("視窗正在關閉...");
                System.exit(0); // 結束程式
            }
        });

        // 顯示視窗
        f.setVisible(true);
    }
}
