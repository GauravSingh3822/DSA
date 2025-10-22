package Arrays_Coding_Question;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Question_1_Rearrange_Array_In_Increasing_Order {
    public static int[] listToArray(int [] arr){
        List<Integer> list = new ArrayList<>();
        Arrays.sort(arr);
        for(int i =0;i<arr.length/2;i++){
            list.add(arr[i]);
        }
        for(int i =arr.length-1;i>=arr.length/2;i--){
            list.add(arr[i]);
        }
        return list.stream().mapToInt(Integer::intValue).toArray();
    }
    public static void main(String[] args) {
        // Convert List to Array
        int [] arr ={8,7,1,6,5,9};
        int[] newArray = listToArray(arr);
        for(int i = 0;i< newArray.length;i++){
            System.out.print(newArray[i]+" ");
        }
    }
}
