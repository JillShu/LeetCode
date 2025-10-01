// https://leetcode.com/problems/longest-consecutive-sequence/

class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums.length <= 0) {
            return 0;
        }
        HashSet<Integer> numsHash = new HashSet<>();
        for (int num : nums) {
            numsHash.add(num);
        }

        int maxLength = 1;
        int right, length;
        for (int num: numsHash) {
            if (!numsHash.contains(num-1)) {
                right = num;
                length = 1;
                while (numsHash.contains(right+1)) {
                    right ++;
                    length++;
                }
                maxLength = Math.max(maxLength, length);
            }
        }
        return maxLength;
    }
}

/*
class Solution:
    def longestConsecutive(self, nums: List[int]) -> int:
        ns = set(nums)
        ml = 0
        for i in ns:   
            if i - 1 not in ns:
                l = 1
                k = i
                while k+1 in ns:
                    l += 1
                    k += 1
                ml = max(ml, l)
        return ml
*/