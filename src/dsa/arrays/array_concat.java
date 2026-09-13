package dsa.arrays;

public class array_concat {

    /*
    You are given an integer array nums of length n.
    Create an array ans of length 2n where ans[i] == nums[i] and ans[i + n] == nums[i]
    for 0 <= i < n (0-indexed).
    Specifically, ans is the concatenation of two nums arrays.
    Return the array ans.
    */
    public int[] getConcatenationMyAns(int[] nums) {
        int[] ans = new int[2*(nums.length)];
        for(int i =0; i<ans.length; i++){
            if(i>=nums.length){
                ans[i] = nums[i-nums.length];
            }else{
                ans[i] = nums[i];
            }
        }
        return ans;
    }

    public int[] getConcatenationModelAnswer(int[] nums){
        int n = nums.length;
        int[] ans = new int[2*n];

        for(int i =0; i<n; i++){
            ans[i] = nums[i];
            ans[i+n]=nums[i];
        }
        System.out.println();
        return ans;
    }
}
