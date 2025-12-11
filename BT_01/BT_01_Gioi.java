package BT_01;

import java.util.Scanner;

public class BT_01_Gioi {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập mật khẩu: ");
        String password = sc.nextLine();
        if(isValidPassword(password)){
            System.out.println("Mật khẩu hợp lệ");
        } else {
            System.out.println("Mật khẩu không hợp lệ");
        }
        sc.close();
    }
public static boolean isValidPassword(String password){
        if(password.length()<8){
            return false;
        }
    String regex = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$!%]).{8,}$";
    return password.matches(regex);
    }
}

