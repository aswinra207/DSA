class Solution {
    public List<Integer> findPeaks(int[] m) {
        int l=1,r=m.length-2;
        List<Integer> res = new ArrayList<>();
        while(l<=r){
            if(m[l]>m[l-1] && m[l]>m[l+1]){
                res.add(l);
            }
            if(l!=r && m[r]>m[r-1] && m[r]>m[r+1]){
                res.add(r);
            }
            l++;
            r--;
        }
        return res;
        
    }
}