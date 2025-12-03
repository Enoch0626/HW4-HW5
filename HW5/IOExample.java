package HW5;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class IOExample {
    public static void main(String[] args) {
        // 使用 java.io 套件中的類別來處理輸入輸出
        try {
            // 建立一個寫入檔案的物件，檔名為 output.txt
            FileWriter fw = new FileWriter("output.txt");
            // 使用 BufferedWriter 與 PrintWriter 提高寫入效率並方便輸出格式
            BufferedWriter bw = new BufferedWriter(fw);
            PrintWriter pw = new PrintWriter(bw);

            pw.println("這是第一行資料");
            pw.println("這是使用 java.io 套件寫入的測試");

            // 關閉串流，確保資料寫入磁碟
            pw.close();

            System.out.println("資料已成功寫入 output.txt");

        } catch (IOException e) {
            // 捕捉可能發生的 I/O 例外
            System.out.println("發生 I/O 錯誤: " + e);
        }
    }
}