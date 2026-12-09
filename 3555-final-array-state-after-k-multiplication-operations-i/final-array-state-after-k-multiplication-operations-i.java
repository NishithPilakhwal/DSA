class Solution {
    public int[] getFinalState(int[] nums, int k, int multiplier) {
        int temp=k;
        while(k!=0)
        {
            int min=nums[0];
            int ind=0;
            for(int i =1;i<nums.length;i++)
            {
                if(nums[i]<min)
                {
                    min =nums[i];
                    ind=i;
                }
            }
            nums[ind]= nums[ind]*multiplier;
            k--;
        }
        return nums;
    }
}