class Solution {
    public int[] leftRightDifference(int[] nums) {
        int rsum[]= new int[nums.length];
        int lsum[] = new int[nums.length];
        
        int sumright=0;
        int sumleft=0;
        int answer[]= new int[nums.length];
        for(int i =0;i<nums.length;i++)

        {
              rsum[i]=sumright;
              sumright +=nums[i];
              lsum[nums.length-1-i]=sumleft;
              sumleft += nums[nums.length-1-i];
           
        }
        for(int i =0;i<nums.length;i++)
        {
            answer[i]=Math.abs(rsum[i]-lsum[i]);

        }
        return answer;
    }
}