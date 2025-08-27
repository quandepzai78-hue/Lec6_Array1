/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lec6_Array;
import java.util.Arrays;

public class ConcatenateArrays {

    // Hàm nối 2 mảng
    public static int[] concatenate(int[] a1, int[] a2) {
        int[] result = new int[a1.length + a2.length];

        // Copy a1 vào result
        for (int i = 0; i < a1.length; i++) {
            result[i] = a1[i];
        }

        // Copy a2 vào sau a1
        for (int i = 0; i < a2.length; i++) {
            result[a1.length + i] = a2[i];
        }

        return result;
    }

    public static void main(String[] args) {
        int[] a1 = {1, 2, 3};
        int[] a2 = {4, 5, 6};

        int[] merged = concatenate(a1, a2);

        System.out.println("New array: " + Arrays.toString(merged));
    }
}

