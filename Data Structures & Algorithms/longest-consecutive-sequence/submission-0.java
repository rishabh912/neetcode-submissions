class Solution {
    public int longestConsecutive(int[] nums) {
        Arrays.sort(nums);
        int max = -1;
        int i=0;
        while (i < nums.length) {
            int j=i;
            int count = 1;
            while (j+ 1 < nums.length 
            && (nums[j+1] == nums[j] + 1 || nums[j+1] == nums[j])) {
                if (nums[j+1] != nums[j]) {
                    count++;
                }
                j++;
            }
            max = Math.max(max, count);
            if (j+1 == nums.length) {
                return max;
            }
            i = j + 1;
        }
        return 0;
    }
}
