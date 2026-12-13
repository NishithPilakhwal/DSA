class Solution {
    public List<Integer> majorityElement(int[] nums) {
        HashMap<Integer, Integer> mp = new HashMap<>();

        for(int i = 0; i < nums.length; i++)
        {
            mp.put(nums[i], mp.getOrDefault(nums[i], 0) + 1);
        }

        int n = nums.length;
        List<Integer> ans = new ArrayList<>();

        for(Map.Entry<Integer, Integer> it : mp.entrySet())
        {
            if(it.getValue() > n / 3)
            {
                ans.add(it.getKey());
            }
        }

        return ans;
    }
}