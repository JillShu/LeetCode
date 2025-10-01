// https://leetcode.com/problems/3sum/description/

class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();

        for (int i = 0; i < nums.length - 2; i++) {
            // Skip duplicates
            if (i > 0 && nums[i] == nums[i - 1]) continue;

            // Early pruning:
            if (nums[i] > 0) break; // smallest number > 0, sum cannot be 0
            if (nums[i] + nums[nums.length - 2] + nums[nums.length - 1] < 0) continue; // too small

            int j = i + 1, k = nums.length - 1;
            while (j < k) {
                int sum = nums[i] + nums[j] + nums[k];
                if (sum == 0) {
                    res.add(Arrays.asList(nums[i], nums[j], nums[k]));
                    while (j < k && nums[j] == nums[j + 1]) j++;
                    while (j < k && nums[k] == nums[k - 1]) k--;
                    j++;
                    k--;
                } else if (sum < 0) {
                    j++;
                } else {
                    k--;
                }
            }
        }

        return res;
    }
}

/*
class Solution:
    def threeSum(self, nums: List[int]) -> List[List[int]]:
        n = len(nums)
        nums.sort()
        res = []

        for i in range(0,n-2):
            if (i > 0 and nums[i] == nums[i - 1]):
                continue
            #  Early pruning:
            if (nums[i] > 0):
                break 
            if (nums[i] + nums[n - 2] + nums[n - 1] < 0):
                continue
            
            j,k = i + 1,n - 1
            while (j < k):
                sum = nums[i] + nums[j] + nums[k]
                if (sum == 0):
                    res.append([nums[i], nums[j], nums[k]])
                    while (j < k and nums[j] == nums[j + 1]):
                        j+=1
                    while (j < k and nums[k] == nums[k - 1]):
                        k-=1
                    j+=1
                    k-=1
                elif (sum < 0):
                    j+=1
                else:
                    k-=1
        
        return res
*/