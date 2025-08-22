/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lesson5_Loop;
import java.util.Scanner;
/**
 *
 * @author ACER
 */
public class Ex_10_Draw_Isosceles_Triangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("+ Enter height: ");
        int h = sc.nextInt();
        
        for (int i = 1; i <= h;i++){
            for (int j = 1; j <= h -i;j++){
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i -1;j++){
                if (j == 1 || j == 2 * i -1 || i == h){
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
