class Solution {
    public boolean hasDuplicate(int[] nums) {
        Map<Integer,Integer> seen = new HashMap<>();
        for(int i=0; i<nums.length; i++) {
            Integer j = seen.get(nums[i]);
            if (j!=null) {
                return true;
            }
            seen.put(nums[i], i);
        }
        return false;
    }
}