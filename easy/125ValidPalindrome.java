// https://leetcode.com/problems/valid-palindrome/description/

class Solution {
    public boolean isPalindrome(String s) {
        int i = 0, j = s.length()-1;
        while (i < j) {
            while(i < j && !isAlphanumeric(s.charAt(i))){
                i++;
            }
             while(j > i &&!isAlphanumeric(s.charAt(j))){
                j--;
            }
            if (Character.toLowerCase(s.charAt(i)) != Character.toLowerCase(s.charAt(j))) {
                return false;
            }
            i++;
            j--;  
        }
        return true;
    }
    public boolean isAlphanumeric(char c){
        if (c >= '0' && c <= '9') {
            return true;
        }
        if (c >= 'a' && c <= 'z') {
            return true;
        }
        if (c >= 'A' && c <= 'Z') {
            return true;
        }
        return false;
    }
}

/*
class Solution:
    def isPalindrome(self, s: str) -> bool:
        left, right = 0, len(s)-1
        while left <= right:
            if not s[left].isalnum():
                left += 1
                continue
            if not s[right].isalnum():
                right -= 1
                continue
            # print (s[left], s[right])
            if s[left].lower() != s[right].lower():
                return False
            left += 1
            right -= 1
        return True
*/