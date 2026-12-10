class Solution {
    public List<Boolean> kidsWithCandies(int[] can, int eC) {
        int max=0;
        ArrayList<Boolean> arr=new ArrayList<>();
        for(int i:can){
            max=Math.max(max,i);
        }
        for(int i:can){
            if(i+eC>=max){
                arr.add(true);
            }else{
                arr.add(false);
            }
        }
        return arr;
        
    }
}