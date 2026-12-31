class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] pre = new int[nums.length];
        int[] pos = new int[nums.length];
        pre[0]=nums[0];
        pos[nums.length-1]=nums[nums.length-1];
        for (int i=1; i<nums.length; i++) {
            pre[i]=pre[i-1]*nums[i];
        }
        // 1.     , 2.   , 4.   , 6
        // 1      , 1x2  , 1x2x4, 1x2x4x6
        // 1x6x4x2, 6x4x2,  6x4 , 6
        for (int j=nums.length-2;j>=0;j--) {
            pos[j]=pos[j+1]*nums[j];
        }

        int[] res = new int[nums.length];
        for (int i=0;i<nums.length;i++) {
            int left = (i == 0) ? 1 : pre[i - 1];
            int right = (i == nums.length - 1) ? 1 : pos[i + 1];
            res[i] = left * right;
        }
        return res;
    }
}  