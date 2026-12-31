class Solution {
    public int longestConsecutive(int[] nums) {
        // Arrays.sort(nums);
        // int max=-1;
        // int i=0;
        // while (i < nums.length) {
        //     int j=i;
        //     int count = 1;
        //     while (j+1 < nums.length 
        //     && (nums[j+1] == nums[j] + 1 || nums[j+1] == nums[j])) {
        //         if (nums[j+1] != nums[j]) {
        //             count++;
        //         }
        //         j++;
        //     }
        //     max = Math.max(max, count);
        //     if (j+1 == nums.length) {
        //         return max;
        //     }
        //     i = j + 1;
        // }
        // return 0;

        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }
        int seq = 0;
        for (int num : set) {
            if (set.contains(num-1)) {
                continue; 
            }
            int count = 1;
            while (set.contains(num + count)) {
                count++;
            }
            seq = Math.max(seq, count);
        }
        return seq;
    }
}
