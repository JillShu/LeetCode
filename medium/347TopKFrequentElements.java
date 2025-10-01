// https://leetcode.com/problems/top-k-frequent-elements/description/

class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        List<Integer>[] bucket = new List[nums.length + 1];

        HashMap<Integer, Integer> frequency = new HashMap<>();

        for (int num : nums) {
            frequency.put(num, frequency.getOrDefault(num,0) + 1);
        }
        for (int key : frequency.keySet()) {
            int freq = frequency.get(key);
            if (bucket[freq] == null) {
                bucket[freq] = new ArrayList<>();
            }
            bucket[freq].add(key);
        }
        int[] ans = new int[k];
        int pos = 0;
        for (int i = bucket.length - 1; i >= 0; i--) {
            if (bucket[i] != null) {
                for (int j = 0; j < bucket[i].size() && pos < k; j++) {
                    ans[pos] = bucket[i].get(j);
                    pos++;
                }
            }
        }
        return ans;
    }
}

/* python version 1, same as java
class Solution:
    def topKFrequent(self, nums: List[int], k: int) -> List[int]:
        freq_map = Counter(nums)
        max_freq = max(freq_map.values())   # maximum frequency in nums

        # only allocate buckets up to max_freq instead of n+1
        bucket = [[] for _ in range(max_freq + 1)]
        for num, freq in freq_map.items():
            bucket[freq].append(num)

        ans = []
        # loop only down to 1, but break early once we collected k
        for freq in range(max_freq, 0, -1):
            for num in bucket[freq]:
                ans.append(num)
                if len(ans) == k:
                    return ans
*/

/* python version 2, heap
    class Solution:
    def topKFrequent(self, nums: List[int], k: int) -> List[int]:
        hmap = Counter(nums)
        heap = []

        for num, count in hmap.items():
            if len(heap) < k:
                heapq.heappush(heap, (count, num))
            else:
                if count > heap[0][0]:
                    heapq.heapreplace(heap, (count, num))

        return [num for count, num in heap]
*/