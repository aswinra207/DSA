class Solution(object):
    def minDeletion(self, s, k):
        f = sorted(Counter(s).values())
        remove = max(0, len(f) - k)
        return sum(f[:remove])
        
        