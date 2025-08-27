/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lec6_Array;
import java.util.Arrays;

public class MergeSortedArrays {

    // Hàm gộp 2 mảng đã sắp xếp
    public static int[] merge(int[] a1, int[] a2) {
        int n1 = a1.length;
        int n2 = a2.length;
        int[] result = new int[n1 + n2];

        int i = 0, j = 0, k = 0;

        // So sánh từng phần tử và chèn vào result
        while (i < n1 && j < n2) {
            if (a1[i] <= a2[j]) {
                result[k++] = a1[i++];
            } else {
                result[k++] = a2[j++];
            }
        }

        // Copy phần còn lại nếu có
        while (i < n1) {
            result[k++] = a1[i++];
        }
        while (j < n2) {
            result[k++] = a2[j++];
        }

        return result;
    }

    public static void main(String[] args) {
        int[] a1 = {1, 4, 6};
        int[] a2 = {2, 3, 5};

        int[] merged = merge(a1, a2);

        System.out.println("Merged array: " + Arrays.toString(merged));
    }
}
