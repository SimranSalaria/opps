package dev.lpa;
import java.util.Scanner;
import java.util.Arrays;

public class Challenge {
    public static void main(String[] args) {
        int[] array = getIntegers(5);

        System.out.println(Arrays.toString(array));
        int[] max = sortedArray(array);
        System.out.println(Arrays.toString(max));
        printArray(max);
    }

    public static int[] getIntegers(int len) {
        Scanner n = new Scanner(System.in);
        int[] newArr = new int[len];
        for (int i = 0; i < len; i++) {
            newArr[i] = n.nextInt();
        }
        return newArr;

    }

    public static int[] sortedArray(int[] array) {
        int[] arrayInt = Arrays.copyOf(array, array.length);
        int temp;
        boolean flag = true;
        while (flag) {
            flag = false;
            for (int i = 0; i < array.length - 1; i++) {
                if (arrayInt[i] < arrayInt[i + 1]) {
                    temp = arrayInt[i];
                    arrayInt[i] = arrayInt[i + 1];
                    arrayInt[i + 1] = temp;
                    flag = true;
                }
            }
        }
        return arrayInt;

    }

    public static void printArray(int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.println("Array element " + i + " = " + array[i]);
        }

    }
}

