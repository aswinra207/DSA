class Solution {
    public String convert(String s, int numRows) {
        if(numRows==1 || numRows>=s.length()){
            return s;
        }
        StringBuilder[] row=new StringBuilder[numRows];

        for(int i=0;i<numRows;i++){
            row[i]=new StringBuilder();
        }
        int curr=0,dir=1;
        for(int i=0;i<s.length();i++){
            row[curr].append(s.charAt(i));
            if(curr==0){
                dir=1;
            }else if(curr==numRows-1){
                dir=-1;
            }
            curr+=dir;
        }
        StringBuilder res=new StringBuilder();
        for(int i=0;i<numRows;i++){
            res.append(row[i]);
        } 
        return res.toString();
    }
}