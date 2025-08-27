/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lec6_Array;
import java.util.Arrays;
import java.util.Scanner;

public class SortAndSearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = new int[5];
        System.out.println("Enter 5 integers:");
        for (int i = 0; i < 5; i++) {
            arr[i] = sc.nextInt();
        }

        // Sắp xếp mảng
        Arrays.sort(arr);
        System.out.println("Sorted array: " + Arrays.toString(arr));

        // Tìm số cần tìm
        System.out.print("Enter a number to find: ");
        int target = sc.nextInt();

        int index = -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                index = i;
                break;
            }
        }

        if (index != -1) {
            System.out.println("The number " + target + " was found at index " + index + ".");
        } else {
            System.out.println("The number " + target + " was not found in the array.");
        }

        sc.close();
    }
}
