class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> findInt = new HashMap<>();
        for (int i=0; i<nums.length; i++) {
                Integer j = findInt.get(target-nums[i]);
            if (j!= null) {
                return new int[]{j,i};
            }
            findInt.put(nums[i], i);
        }
        return new int[0];
    }
}
