import java.util.Scanner;
import java.util.Arrays;

public class minChallenge {
    public static void main(String[] args) {
        int x = readInteger();
        int[] op = readElements(x);
        System.out.println(Arrays.toString(op));
        int mini= findMin(op);
        System.out.println(mini);
    }
    public static int readInteger(){
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the total number of integers");
            int num = sc.nextInt();
            System.out.println("Total elements = " + num );
            return num;
        }
        public static int[] readElements(int numbers){
            Scanner sm = new Scanner(System.in);
            System.out.println("Enter the elements");
            int[]newArr = new int[numbers];
            for(int i=0; i < numbers;i++){
                newArr[i]= sm.nextInt();
            }
            return newArr;
        }
        public static int findMin(int[] array){
            int min = Integer.MAX_VALUE;
            for(int el : array){
                if(el < min){
                    min = el;
                }
            }
            return min;
        }
    }

