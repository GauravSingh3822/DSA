package Arrays_Coding_Question;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Question_3_NonRepeatedElement {
    public static List<Integer> NonRepeated(int []arr){
        List<Integer> list = new ArrayList<>();
        for(int i = 0;i<arr.length;i++){
            boolean isRepeated = false;
            for(int j = 0;j<arr.length;j++){
                if(i!=j && arr[i]==arr[j]){
                    isRepeated=true;
                    break;
                }
            }
            if(!isRepeated) list.add(arr[i]);
        }
        return list;

    }
    public static List<Integer> NonRepeatedOptimal(int []arr){
        List<Integer> list = new ArrayList<>();
        Map<Integer,Integer> map = new HashMap<>();
        for(int num:arr){
            map.put(num, map.getOrDefault(num,0)+1);
        }
        for(Map.Entry<Integer,Integer> entry: map.entrySet()){
            if(entry.getValue()==1){
                list.add(entry.getKey());
            }
        }
        return list;
    }
    public static List<Integer> MoreOptimalApproach(int []arr){
        List<Integer> list = new ArrayList<>();
        for(int i =0;i<arr.length;i++){
            int idx = Math.abs(arr[i])-1;

            if(arr[idx]<0){
                arr[idx]=-arr[idx];
            }else{
                list.add(arr[idx]);
            }
        }
        return list;
    }
    public static void main(String[] args) {
        int [] arr = {1,2,-1,1,3,1};
        List<Integer> integers = NonRepeated(arr);
        for(int x: integers){
            System.out.print(x+" ");
        }
        System.out.println();
        System.out.println("==================================");
        List<Integer> list = NonRepeatedOptimal(arr);
        for(int x: list){
            System.out.print(x+" ");
        }
        System.out.println();
        System.out.println("==================================");
        List<Integer> ans = MoreOptimalApproach(arr);
        for(int x: ans){
            System.out.print(x+" ");
        }



    }
}
