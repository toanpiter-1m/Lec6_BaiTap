
package lec6_Baitap;

import java.util.Scanner;

public class Ex3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("nhap chieu cao: ");
        int h = scanner.nextInt();
        System.out.print("nhap chieu rong: ");
        int r = scanner.nextInt();
        for (int i=0;i<h;i++){
            for (int j=0;j<r;j++){
                System.out.print("*");
            }
            System.out.println(" ");
        }
    }
}
