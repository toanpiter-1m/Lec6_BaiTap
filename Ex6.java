
package lec6_baitap;

import java.util.Scanner;

public class Ex6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("nhap n: ");
        int n = scanner.nextInt();
        int s=0;
        while(n>0){
            s += n%10;
            n /=10;
        }System.out.println("tong cac chu so la: " +s );
    }
}