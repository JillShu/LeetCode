// https://leetcode.com/problems/binary-search/description/
// Runtime 0ms Beats100.00%
// #BinarySearch

class Solution {
    public int search(int[] nums, int target) {
        if (target < nums[0] || target > nums[nums.length - 1]) {
            return -1;
        }
        if (target == nums[0]) {
            return 0;
        }
        int left = 0;
        int right = nums.length;
        // int mid = (left + right)/2;
        while (left < right - 1) {
            // mid = (left + right)/2;
            if (target == nums[(left + right)/2]) {
                return (left + right)/2;
            }
            if (target > nums[(left + right)/2]) {
                left = (left + right)/2;
            } else {
                right = (left + right)/2;
            }
        }
        return -1;
    }
}