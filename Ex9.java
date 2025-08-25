
package Lec6_Baitap;

import java.util.Scanner;

public class Ex9 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n;
        int s=0;
        int a=0;
        System.out.print("nhap so(toi 0 thi dung): ");
         n = scanner.nextInt();
        while (n != 0) {
            s += n;
            a++;
            System.out.print("nhap so (toi 0 thi dung): ");
            n = scanner.nextInt();
        }

        if (a > 0) {
            double tb = (double) s / a;
            System.out.println("tong trung binh: " + tb);
        } else {
            System.out.println("khong co so");
        }
    }
}
