class Solution {
    public boolean hasDuplicate(int[] nums) {
        if (nums.length < 1) return false;
        int temp = nums[0];
        Set<Integer> set = new HashSet<Integer>();
        set.add(temp);
        for (int i=1;i<nums.length;i++) {
            if (set.contains(nums[i])) {
                return true;
            } else {
                set.add(nums[i]);
            }
        }
        return false;
    }
}