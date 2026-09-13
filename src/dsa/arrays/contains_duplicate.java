package dsa.arrays;
import java.util.HashSet;

public class contains_duplicate {
    /*
    Given an integer array nums, return true if any value appears more than once in the array,
    otherwise return false.
    */
    public boolean hasDuplicate(int[] nums) {

        /*boolean flag = false;
        for(int i = 0; i<nums.length; i++){
            for(int j=0; j<nums.length; j++){
                if(i==j){
                    continue;
                }else if(nums[i] == nums[j]){
                    flag = true;
                }
            }
        }
        return flag;*/

        HashSet<Integer> seen = new HashSet<>();
        boolean flag = false;
        for (int num : nums) {
            if (seen.contains(num)) {
                return true;
            } else {
                seen.add(num);
            }
        }
        return flag;
    }
}
