class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] ans = new int[2]; 
        HashMap <Integer, Integer> map = new HashMap<>(); // element -> index 
        for(int i =0; i<nums.length; i++)
        {
            int required = target - nums[i]; 
            if(map.containsKey(required))
            {
                ans[0]=map.get(required); 
                ans[1]=i; 
                return ans; 
            }
            map.put(nums[i],i); 
        }
        return ans; 
        
    }
}
