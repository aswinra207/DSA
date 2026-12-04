class Solution {
    public int subarraySum(int[] nums, int k) {
        int sum=0;
        int count=0;
        HashMap<Integer,Integer> res = new HashMap<>();
        res.put(0,1);
        for(int i : nums){
            sum+=i;
            int rem = sum-k;
            if(res.containsKey(rem)){
                count+=res.get(rem);
            }
            res.put(sum,res.getOrDefault(sum,0)+1);
        }
        return count;
        
    }
}