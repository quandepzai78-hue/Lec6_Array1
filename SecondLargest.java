/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lec6_Array;
import java.util.Scanner;

public class SecondLargest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        if (n < 2) {
            System.out.println("Array must have at least 2 elements!");
            return;
        }

        int[] arr = new int[n];
        System.out.println("Enter " + n + " integers:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Khởi tạo largest và secondLargest
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int num : arr) {
            if (num > largest) {
                secondLargest = largest; // cập nhật số lớn thứ 2
                largest = num;           // cập nhật số lớn nhất
            } else if (num > secondLargest && num < largest) {
                secondLargest = num;     // cập nhật nếu num nằm giữa
            }
        }

        if (secondLargest == Integer.MIN_VALUE) {
            System.out.println("No second-largest element (all elements may be equal).");
        } else {
            System.out.println("The second-largest element is: " + secondLargest);
        }

        sc.close();
    }
}
