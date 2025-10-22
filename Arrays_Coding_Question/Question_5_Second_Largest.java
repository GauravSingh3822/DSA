package Arrays_Coding_Question;


import java.util.Arrays;
import java.util.NoSuchElementException;

public class Question_5_Second_Largest {
    public static int second(int[]arr,int n){
        if(n<2){
            return -1;
        }
        int first=Integer.MIN_VALUE;
        int second=Integer.MIN_VALUE;
        for(int i =0;i<n;i++){
            if(first<arr[i]){
                first = arr[i];
            }
        }
        for(int i =0;i<n;i++){
            if(second<arr[i] && first!=arr[i]){
                second =arr[i];
            }
        }
        return second;
    }
    public static int secondLargestElement(int [] arr){
        return Arrays.stream(arr)
                .boxed()
                .distinct()
                .sorted((a, b)-> b-a)
                .skip(1)
                .findFirst()
                .orElseThrow(() ->
                        new NoSuchElementException("Array doesn't have a second largest element"));
    }
    public static void main(String[] args) {
        int []arr={1,2,3,4,5,6,
                7,8,9,10,11,12,13,14,
                15,16,17,18,19,20,21,
                22,23,24,25,26,27,28,
                29,30,31,32,33,34,35,
                36,37,38,39,40,41,42,
                43,44,45,46,47,48,49,
                50};
        int n = arr.length;
//        Question_5_Second_Largest question5SecondLargest=new Question_5_Second_Largest();
//        System.out.println(question5SecondLargest.second(arr, n));
        //System.out.println(second(arr, n));
        int secondLargestElement = secondLargestElement(arr);
        System.out.println(secondLargestElement);

    }
}
