class Solution {
    public int removeDuplicates(int[] nums) {
        List<Integer> res = new ArrayList<>();
        for(int i : nums){
            if(!res.contains(i)){
                res.add(i);
            }
        }  
        for (int i = 0; i < res.size(); i++) {
            nums[i] = res.get(i);
        }

        return res.size();
    }
}