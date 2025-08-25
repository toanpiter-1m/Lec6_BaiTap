
package lec6_Baitap;

import java.util.Scanner;

public class Ex1{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("nhap n: ");
        int n = scanner.nextInt();
        int s=0;
        for (int i=1;i<=n;i++){
            s+=i;
        } System.out.println("tong cac so tu 1 den " +n +"la: " +s);
        
    } 
}