class Solution {
    public int ispalin(int i,int j,String s){
        int len=0;
        while(i>=0 && j<s.length()){
            if(s.charAt(i)==s.charAt(j)){
                len=j-i+1;
                i--;
                j++;
            }
            else{
                return len;
            }
        }
        return len;
    }
    public String longestPalindrome(String s) {
        int start=0,end=0;
        for(int i=0;i<s.length();i++){
            int odd=ispalin(i,i+1,s);
            int even=ispalin(i,i,s);
            int maxlen=Math.max(odd,even);
            if(maxlen>end-start+1){
                start=i-(maxlen-1)/2;
                end=i+maxlen/2;
            }
        }
        return s.substring(start,end+1);
    }
}