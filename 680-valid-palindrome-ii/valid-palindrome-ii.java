class Solution {
    public Boolean ispalin(int i,int j,String s){
        while(i<j){
            if(s.charAt(i)!=s.charAt(j)){
                return false;
            }
            else{
                i++;
                j--;
            } 

        }
        return true;
    }
    public boolean validPalindrome(String s) {
        int i=0,j=s.length()-1;
        while(i<j){
            if(s.charAt(i)!=s.charAt(j)){
                return ispalin(i+1,j,s) || ispalin(i,j-1,s);
            }
            else{
                i++;
                j--;
            }
        }
        return true;
    }
}