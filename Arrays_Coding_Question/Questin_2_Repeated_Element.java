package Arrays_Coding_Question;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.SubmissionPublisher;

public class Questin_2_Repeated_Element {
    // 1. Brute Force Approach
    public static List<Integer> Repeated(int[] arr) {
        List<Integer> repeadted = new ArrayList<>();
        for(int i =0;i<arr.length;i++){
            for(int j = i+1;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    if(!repeadted.contains(arr[i])){
                        repeadted.add(arr[i]);
                    }
                }
            }
        }
        return repeadted;

    }
    // 2. Optimal Approach
    public  static List<Integer> Repeated_Optimal(int[] arr) {
        Map<Integer,Integer> map = new HashMap<>();
        List<Integer> repeated = new ArrayList<>();
        for(int num : arr){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        for(Map.Entry<Integer,Integer> entry:map.entrySet()){
            if(entry.getValue()>1){
                repeated.add(entry.getKey());
            }
        }
        return repeated;
    }
    public static void main(String[] args) {
        int [] arr = {1,2,2,3,4,4,5,2};
        List<Integer> repeated = Repeated(arr);
        for(int x:repeated) {
            System.out.print(x+" ");
        }
        System.out.println();
        System.out.println("======================================");
        List<Integer> repeated_optimal = Repeated_Optimal(arr);
        for(int x:repeated_optimal) {
            System.out.print(x+" ");
        }


    }
}
