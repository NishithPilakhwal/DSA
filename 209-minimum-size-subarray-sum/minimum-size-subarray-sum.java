class Solution {
    public int minSubArrayLen(int target, int[] nums) {

        int lind = 0;
        int maxlen = Integer.MAX_VALUE;
        int i = 1;
        int sum = nums[0];
        int len = 1;
        boolean chc = false;

        while(lind < nums.length)
        {
            if(i == nums.length)
            {
                if(sum >= target)
                {
                    maxlen = Math.min(maxlen, len);
                    chc = true;

                    sum = sum - nums[lind];
                    len--;
                    lind++;
                }
                else
                {
                    break;
                }
            }
            else if(i != nums.length)
            {
                if(sum < target)
                {
                    sum += nums[i++];
                    len++;
                }
                else
                {
                    maxlen = Math.min(maxlen, len);
                    sum = sum - nums[lind];
                    lind++;
                    len--;
                    chc = true;
                }
            }
        }

        if(chc)
        {
            return maxlen;
        }
        else
        {
            return 0;
        }
    }
}