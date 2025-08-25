
package Lec6_Baitap;

import java.util.Scanner;

public class Ex8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n;
            System.out.print("nhap so tu 1 den 10: ");
            n = scanner.nextInt();
         while (n < 1 || n > 10){
              System.out.println("nhap sai: ");
              n = scanner.nextInt();
         }
        System.out.println("ban da nhap: " + n);
    }
}
