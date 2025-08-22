
package Lesson5_Loop;
import java.util.Random;

public class Ex_11_Roll_Double {
    public static void main(String[] args) {
        Random rd = new Random();
        int d1,d2;
        int count =0;
        do {
            d1 = rd.nextInt(6) +1;
            d2 = rd.nextInt(6) +1;
            count++;
            System.out.println("- Roll " + count + ": " + d1 + " and " + d2);
        } while (d1 != d2);
        System.out.println("-> You rolled doubles after " + count + " tries!");
    }
}
