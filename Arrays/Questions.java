package Arrays;

import java.util.HashMap;

public class Questions {

    public static int[] twoSum(int[]arr,int target){
        HashMap<Integer,Integer> map = new HashMap<>();
        for (int i = 0; i < arr.length ; i++){
            int rem = target - arr[i];
            if(map.containsKey(rem)){
                return new int[]{map.get(rem),i};
            }else{
                map.put(arr[i], i);
                System.out.println(map.get(rem));
            }

        }
        return new int[]{};
    }


//    public  static int[] two_sum(int []arr,int target){
//        for(int i =0;i< arr.length ;i++){
//            for(int j =i+1;j< arr.length;j++){
//                if(arr[i]+arr[j]==target){
//                    return new int[]{i,j};
//                }
//            }
//        }
//        return new int[]{};
//
//    }
    public static void main(String[] args) {
        System.out.println("Hello Gaurav Start DSA Question");
        int [] arr = {2,7,11,13};
        int target = 9;

        int[] ints = twoSum(arr, target);
        for(int i =0;i< ints.length;i++){
            System.out.print(i+" ");
        }

    }
}
