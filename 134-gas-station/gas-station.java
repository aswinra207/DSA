class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int sum1=0,sum2=0;
        for(int i : gas){
            sum1+=i;
        }
        for(int i : cost){
            sum2+=i;
        }
        if(sum1<sum2) return -1;

        int tank=0,index=0;
        for(int i=0;i<gas.length;i++){
            tank+=gas[i]-cost[i];
            if(tank<0){
                tank=0;
                index=i+1;
            }
        }
        return index;
    }
}