// https://leetcode.com/problems/search-insert-position/description/
// Runtime 0ms Beats100.00%
// #BinarySearch

class Solution {
    public int searchInsert(int[] nums, int target) {
        int left = 0, right = nums.length-1;
        while (left <= right) {
            if (nums[left] > target) {return left;}
            if (nums[right] < target) {return right+1;}
            int mid = left + (right-left)/2;
            if (nums[mid] == target) {
                return mid;
            }
            if (nums[mid] > target) {
                right = mid-1;
            } else {
                left = mid+1;
            }
        }
        return left+1;
    }
}