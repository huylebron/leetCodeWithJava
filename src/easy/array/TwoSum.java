package easy.array;

import java.util.HashMap;
import java.util.Map;

public class TwoSum {

    public  int[] twoSum ( int [] nums , int target ) {

        Map<Integer, Integer> map = new HashMap<>();

        for ( int i  = 0 ; i < nums.length ; i++) {
            int diff = target - nums[i];
            if ( map.containsKey(diff)) {
                return  new int[]{ map.get(diff),i};
            }
            map.put(nums[i],i);
        }

        return new int[]{};


    }
    public static void main(String[] args) {

        TwoSum sol = new TwoSum();
        int[] nums = {3,2,4};
        int target = 6;
        int[] res = sol.twoSum(nums,target);
        for ( int i : res ){
            System.out.print("[ " + i + " ]");
        }

    }
}