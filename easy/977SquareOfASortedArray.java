// https://leetcode.com/problems/squares-of-a-sorted-array/description/
// Runtime 1ms Beats100.00%

class Solution {
    public int[] sortedSquares(int[] nums) {
        int res[] = new int[nums.length];
        if (nums[0] >=0) {
            for (int i = 0; i < nums.length; i++) {
                res[i] = nums[i]*nums[i];
            }
            return res;
        }
        if (nums[nums.length-1] <= 0) {
            for (int i = 0; i < nums.length; i++) {
                res[nums.length-1-i] = nums[i]*nums[i];
            }
            return res;
        }

        // find the first non-negative number, same as search insert when target is 0
        int pPosition = -1;
        int left = 0, right = nums.length-1;
        while (left <= right) {
            if (nums[left] > 0) {pPosition = left; break;}
            if (nums[right] < 0) {pPosition = right+1; break;}
            int mid = left + (right-left)/2;
            if (nums[mid] == 0) {
                pPosition = mid;
                break;
            }
            if (nums[mid] > 0) {
                right = mid-1;
            } else {
                left = mid+1;
            }
        }
        if (pPosition == -1) {
            pPosition = left+1;
        } 
        // System.out.println(pPosition);

        int nPosition = pPosition-1;
        int j = 0;
        // merge sort
        while (nPosition >=0 && pPosition <= nums.length-1) {
            if (nums[nPosition] + nums[pPosition] <= 0) {
                res[j++] = nums[pPosition]*nums[pPosition];
                pPosition++;
            } else {
                res[j++] = nums[nPosition]*nums[nPosition];
                nPosition--;
            }
        }
        if (nPosition < 0) {
            while (pPosition <= nums.length-1) {
                res[j++] = nums[pPosition]*nums[pPosition];
                pPosition++;
            }
        } else if (pPosition > nums.length-1) {
            while (nPosition >= 0) {
                res[j++] = nums[nPosition]*nums[nPosition];
                nPosition--;
            }
        }
        return res;        
    }
}