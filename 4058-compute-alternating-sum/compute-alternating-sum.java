class Solution {
    public int alternatingSum(int[] nums) {
        int anssum=0;
        for(int i =0;i<nums.length;i++)
        {
            if((i+1)%2==0)
            {
                anssum -=nums[i];
            }
            else
            {
                anssum +=nums[i];
            }
        }
        return anssum;
    }
}