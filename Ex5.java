
package lec6_Baitap;

import java.util.Scanner;

public class Ex5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("nhap n: ");
        int n = scanner.nextInt();
        if (n<0){
            System.out.println("nhap sai");
        }else{
            int s =1;
            for (int i=1;i<=n;i++){
            s*=i;
        } System.out.println("giai thu cua " +n +" la: " +s);
    } 
    }
}
