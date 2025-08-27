/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lec6_Array;
import java.util.ArrayList;
import java.util.Arrays;

public class ArrayListConversion {

    // 1. Chuyển từ Array -> ArrayList
    public static ArrayList<String> arrayToArrayList(String[] arr) {
        ArrayList<String> list = new ArrayList<>();
        for (String s : arr) {
            list.add(s);
        }
        return list;
    }

    // 2. Chuyển từ ArrayList -> Array
    public static String[] arrayListToArray(ArrayList<String> list) {
        return list.toArray(new String[0]); // cách ngắn gọn
    }

    public static void main(String[] args) {
        // Test arrayToArrayList
        String[] arr = {"Ann", "Bob"};
        ArrayList<String> list = arrayToArrayList(arr);
        System.out.println("Array to ArrayList: " + list);

        // Test arrayListToArray
        ArrayList<String> list2 = new ArrayList<>(Arrays.asList("Charles", "David"));
        String[] arr2 = arrayListToArray(list2);
        System.out.println("ArrayList to Array: " + Arrays.toString(arr2));
    }
}   
