// https://leetcode.com/problems/product-of-array-except-self/

class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] prefix = new int[nums.length];
        prefix[0] = 1;
        for (int i = 1; i < n; i++) {
           prefix[i] = prefix[i-1] * nums[i-1]; 
        }
        int suffix = 1;
        for (int i = n-1; i >= 0; i--) {
            prefix[i] = prefix[i] * suffix;
            suffix = suffix*nums[i];
        }
        return prefix;
    }
}

/*
class Solution:
    def productExceptSelf(self, nums: List[int]) -> List[int]:
        n = len(nums)
        # Build prefix products
        res = [1] * n
        for i in range(1, n):
            res[i] = res[i-1] * nums[i-1]

        # Multiply by suffix products
        suffix = 1
        for i in range(n-1, -1, -1):
            res[i] *= suffix
            suffix *= nums[i]

        return res

*/