// https://leetcode.com/problems/minimum-window-substring/description/

class Solution {
    public String minWindow(String s, String t) {
        if (t.length() > s.length()) return "";
        int[][] count = new int[2][128];  // full ASCII coverage
        int totalCount = 0, currentCount = 0;
        
        for (char c : t.toCharArray()) {
            if (count[0][c] == 0) totalCount++;
            count[0][c]++;
        }

        char[] sArray = s.toCharArray();
        int left = 0, right = 0;
        int bestLen = Integer.MAX_VALUE, bestLeft = 0;

        while (right < sArray.length) {
            char rc = sArray[right];
            if (count[0][rc] > 0) {
                count[1][rc]++;
                if (count[1][rc] == count[0][rc]) {
                    currentCount++;
                }
            }

            while (currentCount == totalCount) {
                if (right - left + 1 < bestLen) {
                    bestLen = right - left + 1;
                    bestLeft = left;
                }
                char lc = sArray[left];
                if (count[0][lc] > 0) {
                    count[1][lc]--;
                    if (count[1][lc] < count[0][lc]) {
                        currentCount--;
                    }
                }
                left++;
            }
            right++;
        }
        return bestLen == Integer.MAX_VALUE ? "" : s.substring(bestLeft, bestLeft + bestLen);
    }
}

/*
class Solution:
    def minWindow(self, s: str, t: str) -> str:
        if len(t) > len(s):
            return ""
        need, have = [0] * 128, [0] * 128
        t_ct, c_ct = 0, 0
        
        for c in t:
            if need[ord(c)] == 0:
                t_ct += 1
            need[ord(c)] += 1
        
        l, r, best_l = 0, 0, 0
        best_len = len(s) + 1

        while r < len(s):
            index_rc = ord(s[r])
            if (need[index_rc] > 0):
                have[index_rc] += 1
                if (have[index_rc] == need[index_rc]):
                    c_ct += 1

                while c_ct == t_ct:
                    if (r - l + 1) < best_len:
                        best_len = r - l + 1
                        best_l = l
                    index_lc = ord(s[l])
                    if (need[index_lc] > 0):
                        have[index_lc] -= 1
                        if have[index_lc] < need[index_lc]:
                            c_ct -= 1
                    l += 1
            r += 1
        
        if best_len == (len(s) + 1):
            return ""
        return s[best_l:best_l + best_len]
*/