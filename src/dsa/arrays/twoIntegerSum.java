package dsa.arrays;

import java.util.HashMap;

public class twoIntegerSum {
    public int[] twoSum(int[] nums, int target) {
        /*
        ArrayList<Integer> holder = new ArrayList<>();
        for(int i = 0; i < nums.length; i++){
            for(int j = i+1; j< nums.length; j++){
                if(nums[i] + nums[j] == target){
                    holder.clear();
                    holder.add(i);
                    holder.add(j);
                }
            }
        }

        return
        int[] array = new int[holder.size()];
        for(int i = 0; i<array.length; i++){
            array[i] = holder.get(i);
        }  n array;
        */

        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i< nums.length; i++ ){
            map.put(nums[i], i);
        }

        for(int i = 0; i< nums.length; i++){
            int answer = target - nums[i];
            if(map.containsKey(answer) && (i != map.get(answer))){
                return new int[]{i, map.get(answer)};
            }
        }
        return new int[]{};

        //convert the given array into a hashmap and then finds the target number
        //each iteration and checks hashmap to see if target is there.
    }
}
