class Solution {
    public int subsetXORSum(int[] nums) {
        return subset(nums,0,0);
      
    }

    public int subset(int nums[], int i, int xor){
        if(i==nums.length){
            return xor;
        }

        int inc = subset(nums,i+1,xor^nums[i]);
        int exc = subset(nums,i+1,xor);

        return inc+exc;

    }
}