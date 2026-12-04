class Solution {
    public int findMirrorException(int[] nums) {
        if(nums.length==1 && nums[0]<10) return -1;
        HashSet<Integer> res = new HashSet<>();
        for(int i : nums){
            res.add(i);
        }
        for(int i : res){
            if(res.contains(rev(i))){
                continue;
            }else{
                return i;
            }
        }
        return -1;

        
    }
    private int rev(int num){
        int rev=0;

        while(num!=0){
            int digit=num%10;
            rev=rev*10+digit;
            num/=10;
        }
        return rev;
    }
}