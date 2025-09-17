package dev.lpa;

import java.util.Arrays;
import java.util.Random;

public class Reverse {
    public static void main(String[] args) {
        int[] unsortedArr = getArray(5);
        System.out.println(Arrays.toString(unsortedArr));
        int[] pop = getUnsortedArray(new int[]{23,89,1,90,65});
        System.out.println(Arrays.toString(pop));
    }

    public static int[] getArray(int len){
        Random random = new Random();
        int[] newArr = new int[len];
        for(int i=0;i<len;i++){
            newArr[i] = random.nextInt(200);
        }
        return newArr;
    }
    private static int[] getUnsortedArray(int[] array){
        System.out.println(Arrays.toString(array));
        int[] pop = Arrays.copyOf(array,array.length);
        boolean yes = true;
        int temp;
        //swaping frst use while loop
        while (yes){
           yes = false;
            for(int i= 0;i < array.length-1;i++ ){
                if(pop[i] < pop[i + 1]){
                    temp = pop[i];
                    pop[i]=pop[i+1];
                    pop[i+1]=temp;
                    yes = true;
                }
            }
        }
        return pop;
    }
}
