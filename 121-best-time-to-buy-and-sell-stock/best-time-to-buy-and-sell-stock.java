class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;
        int max=0,min=Integer.MAX_VALUE;
        for(int i:prices){
           
            min=Math.min(i,min);
            int p=i-min;
            max=Math.max(p,max);
        }
        return max;
    }
}