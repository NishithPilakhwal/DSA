class Solution {
    public int minElement(int[] nums) {
        int min =Integer.MAX_VALUE;
        for(int i =0;i<nums.length;i++)
        {
            int rem =0;
            int ans=0;
            int temp=nums[i];
            while(temp!=0)
            {
                rem = temp%10;
                ans = ans+rem;
                temp=temp/10;
            }
            min = Math.min(ans,min);
        }
        return min;
    }
}