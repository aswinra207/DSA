class Solution(object):
    def lengthOfLongestSubstring(self, s):
        l=0
        max_len=0
        res=set()
        for i in range(len(s)):
            while s[i] in res:
                res.remove(s[l])
                l+=1
            res.add(s[i])
            max_len=max(max_len,i-l+1)

        return max_len
        