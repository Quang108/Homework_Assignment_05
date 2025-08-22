
package Lesson5_Loop;
import java.util.Scanner;

public class Ex_12_PrimeNumCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("+ Enter An integer number greater than 1: ");
        int n = sc.nextInt();
        
        if (n <= 1 ){
            System.out.println("-> INVALID");
        } else {
            boolean isPrime = true;
            for (int i = 2; i <= Math.sqrt(n);i++){
                if (n % i == 0){
                    isPrime = false;
                    break;
                }
            }
            if (isPrime){
                    
                System.out.println(n + " is a prime number! ");
            } else {
                System.out.println(n + "is not a prime number!");
            }
            
        }
        
    }
}
