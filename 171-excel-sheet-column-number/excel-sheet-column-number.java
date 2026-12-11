class Solution {
    public int titleToNumber(String cT) {
        int res=0;
        for(int i=0;i<cT.length();i++){
            int val=cT.charAt(i)-'A'+1;
            res=res*26+val;
        }
        return res;
    }
}