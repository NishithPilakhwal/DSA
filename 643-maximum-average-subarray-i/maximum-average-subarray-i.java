class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double maxavg=0;
        double sum=0;
        for(int i=0;i<k;i++)
        {
            sum += nums[i];
        }
        maxavg = (double)(sum/k);
        sum = maxavg;
        for(int i =k;i<nums.length;i++)
        {
            sum =sum - (double)nums[i-k]/k + (double)nums[i]/k;
         maxavg=Math.max(maxavg,sum );
        }
        return maxavg;
    }
}