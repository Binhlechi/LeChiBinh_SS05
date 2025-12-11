package BT_02;
import java.util.Random;
import java.util.Scanner;
public class BT_02_Gioi {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập độ dài n: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("n phải lớn hơn 0!");
            return;
        }

        String randomString = generateRandomString(n);
        System.out.println("Chuỗi ngẫu nhiên: " + randomString);

        sc.close();
    }

    public static String generateRandomString(int n) {
        // Bộ ký tự được phép
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ" +
                "abcdefghijklmnopqrstuvwxyz" +
                "0123456789";

        Random random = new Random();

        // Dùng StringBuilder hiệu quả cho n lớn
        StringBuilder sb = new StringBuilder(n);

        for (int i = 0; i < n; i++) {
            int index = random.nextInt(chars.length()); // chọn ngẫu nhiên 1 ký tự
            sb.append(chars.charAt(index));
        }

        return sb.toString();
    }
}
