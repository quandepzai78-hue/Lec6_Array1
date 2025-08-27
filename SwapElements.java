/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lec6_Array;

import java.util.Arrays;

public class SwapElements {

    // Hàm hoán đổi 2 phần tử
    public static void swap(int[] arr, int index1, int index2) {
        int temp = arr[index1];
        arr[index1] = arr[index2];
        arr[index2] = temp;
    }

    public static void main(String[] args) {
        int[] arr = {10, 20, 30};

        System.out.println("Original array: " + Arrays.toString(arr));

        swap(arr, 0, 2); // hoán đổi phần tử ở vị trí 0 và 2

        System.out.println("Array after swap: " + Arrays.toString(arr));
    }
}

