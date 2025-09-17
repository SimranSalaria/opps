public class Arrays {
    public static void main(String[] args) {
        int[] myIntArray = new int[10];
        myIntArray[3]=24;
        myIntArray[6]=87;
        myIntArray[9]=98;
        System.out.println(myIntArray[6]);
        System.out.println(myIntArray[9]);

        int[] firstFivePositive ={1,2,3,4,5};
        System.out.println("first element = "+ firstFivePositive[0] );
        int size = firstFivePositive.length;
        System.out.println("the length is = "+size);
        System.out.println("the last element = "+ firstFivePositive [size-1]);

        int[] myNewArray = {5,4,3,2,1};
        for(int i=0;i<myNewArray.length;i++) {
            System.out.println(myNewArray[i] + " ");
        }


        int[] arr = {6,6,7,8,9,0};
            for(int j : arr){
                System.out.println(j);
            }
        int[] num = {2,3,4,5,6};
            int sum = 0;
            for(int add : num){
                sum += add;
            }
            System.out.println("sum of the numbers is " + sum);

        }
    }

