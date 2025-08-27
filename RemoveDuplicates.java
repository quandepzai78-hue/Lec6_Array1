/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lec6_Array;

import java.util.ArrayList;
import java.util.Scanner;

public class RemoveDuplicates {

    // Hàm xóa phần tử trùng lặp
    public static ArrayList<Integer> removeDuplicates(ArrayList<Integer> list) {
        ArrayList<Integer> result = new ArrayList<>();

        for (int num : list) {
            if (!result.contains(num)) { // nếu chưa có thì mới thêm
                result.add(num);
            }
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        System.out.println("Enter " + n + " integers:");
        for (int i = 0; i < n; i++) {
            numbers.add(sc.nextInt());
        }

        ArrayList<Integer> uniqueNumbers = removeDuplicates(numbers);

        System.out.println("Original list: " + numbers);
        System.out.println("List without duplicates: " + uniqueNumbers);

        sc.close();
    }
}

