// https://leetcode.com/problems/pascals-triangle/description/
// Runtime 0ms Beats100.00%
// #BinarySearch


class Solution {
    public List<List<Integer>> generate(int numRows) {
        Integer[] current = new Integer[1];
        current[0] = 1;
        List<List<Integer>> res = new ArrayList<>();
        res.add(Arrays.asList(current));
        for (int i = 1; i < numRows; i++) {
            Integer[] next = new Integer[i+1];
            next[0] = 1;
            for (int j = 1; j < i; j++) {
                next[j] = current[j-1] + current[j];
            }
            next[i] = 1;
            res.add(Arrays.asList(next));
            current = next;
        }
        return res;
    }
}