
package Lec6_Baitap;
import java.util.Random;
import java.util.Scanner;
public class Ex7 {
    public static void main(String[] args) {
        Random random = new Random();
        int r = random.nextInt(100)+1;
        Scanner scanner = new Scanner(System.in);
        System.out.print("nhap so: ");
        int n = scanner.nextInt();
        while(n != r){
             n = scanner.nextInt();
            if (n > r){
                System.out.println("so nho hon so random");
            }else if(n < r){
                System.out.println("so lon hon so random");
            }else {
                 System.out.println("chuc mung");
            }
        }
                
    }
}
