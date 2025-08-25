
package lec6_Baitap;

import java.util.Scanner;

public class Ex2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("nhap n: ");
        int n = scanner.nextInt();
        int t=0;
        for (int i=1;i<=10;i++){
            t=n*i;
            System.out.println(+n +"x" +i +"="+t );
        }
        
    }
}