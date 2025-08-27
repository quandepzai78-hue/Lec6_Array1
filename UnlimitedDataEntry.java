/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lec6_Array;
import java.util.ArrayList;
import java.util.Scanner;

public class UnlimitedDataEntry {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.println("Enter integers (-1 to stop):");
        while (true) {
            int num = sc.nextInt();
            if (num == -1) {
                break; // dừng nhập
            }
            numbers.add(num);
        }

        // Tính tổng
        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }

        System.out.println("Numbers entered: " + numbers);
        System.out.println("The sum is: " + sum);

        sc.close();
    }
}

