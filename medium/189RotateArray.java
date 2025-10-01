// https://leetcode.com/problems/rotate-array/
// Runtime 0ms Beats100.00%


class Solution {
    public void rotate(int[] nums, int k) {
        k = k%nums.length;
        flip(nums, 0, nums.length-1);
        flip(nums, 0, k-1);
        flip(nums, k, nums.length-1);
    }
    public void flip(int[] nums, int left, int right) {
        int length = right-left+1;
        int swap;
        for (int i = 0; i < length/2; i++) {
            swap = nums[left+i];
            nums[left+i] = nums[right-i];
            nums[right-i] = swap;
        }
    }
}
