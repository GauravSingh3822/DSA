package Arrays_Coding_Question;

import java.util.ArrayList;
import java.util.List;
import java.util.*;

public class Question_9_Find_Symmetric_Pairs {
    public static List<List<Integer>> findSymmetricPairs(int [][] arr){
        List<List<Integer>> list = new ArrayList<>();
        int n = arr.length;
        for(int i =0;i<n;i++){
            for(int j = i+1;j<n;j++){
                if(arr[i][0]==arr[j][1] && arr[i][1]==arr[j][0]){
                    list.add(Arrays.asList(arr[i][0],arr[i][1]));
                }
            }
        }
        return list;
    }
    public static List<List<Integer>> findSymmetricPairsOptimal(int[][] arr){
        int n = arr.length;
        List<List<Integer>> result = new ArrayList<>();
        Map<Integer,Integer> map = new HashMap<>();
        for(int i = 0;i<n;i++){
            int first = arr[i][0];
            int second = arr[i][1];
            // check if reverse pair exists
            if (map.containsKey(second) && map.get(second) == first) {
                result.add(Arrays.asList(second, first));
            } else {
                map.put(first, second);
            }
        }
        return result;
    }
    public static void main(String [] args){
        int[][] arr = {
                {1, 2}, {3, 4}, {5, 9}, {2, 1}, {4, 3}
        };

        List<List<Integer>> res = findSymmetricPairs(arr);
        System.out.println(res);
        System.out.println();
        System.out.println("===============================");
        List<List<Integer>> list = findSymmetricPairsOptimal(arr);
        System.out.println(list);



    }
}
