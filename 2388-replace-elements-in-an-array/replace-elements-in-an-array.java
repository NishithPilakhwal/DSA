class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> ng=new HashMap<>();
        for(int i =0;i<nums.length;i++)
        {
ng.put(nums[i],i);
        }
        for(int i =0;i<operations.length;i++)
        {
            if(ng.containsKey(operations[i][0]))
            {
                nums[ng.get(operations[i][0])]=operations[i][1];
                ng.put(operations[i][1],ng.get(operations[i][0]));

                ng.remove(operations[i][0]);
            }
        }
        return nums;
    }
}