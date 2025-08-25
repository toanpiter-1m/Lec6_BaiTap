
package lec6_Baitap;

import java.util.Scanner;

public class Ex4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("nha chieu cao: ");
        int h = scanner.nextInt();
        for (int i=0;i<=h;i++){
            for (int j=1;j<=i;j++){
                System.out.print(j);
            }
            System.out.println(" ");
        }
    }
}
