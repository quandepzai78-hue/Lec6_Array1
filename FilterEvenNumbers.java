/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lec6_Array;
import java.util.ArrayList;
import java.util.Scanner;

public class FilterEvenNumbers {

    // Hàm lọc số chẵn
    public static ArrayList<Integer> filterEven(int[] arr) {
        ArrayList<Integer> evenList = new ArrayList<>();

        for (int num : arr) {
            if (num % 2 == 0) {
                evenList.add(num);
            }
        }

        return evenList;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter " + n + " integers:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        ArrayList<Integer> result = filterEven(arr);

        System.out.println("Even numbers: " + result);

        sc.close();
    }
}

