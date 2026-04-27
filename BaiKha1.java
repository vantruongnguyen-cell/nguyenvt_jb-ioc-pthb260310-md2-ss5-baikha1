package BaiTapVeNhaSession5;
import java.util.Scanner;
import java.util.regex.Pattern;

public class BaiKha1 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Nhập email: ");
            String email = sc.nextLine().trim(); // loại bỏ khoảng trắng

            if (isValidEmail(email)) {
                System.out.println("Email hợp lệ");
            } else {
                System.out.println("Email không hợp lệ");
            }

            sc.close();
        }

        public static boolean isValidEmail(String email) {
            String regex = "^[A-Za-z0-9._]+@[A-Za-z0-9]+(\\.[A-Za-z0-9]+)*\\.[A-Za-z]{2,6}$";
            return Pattern.matches(regex, email);
        }
}
