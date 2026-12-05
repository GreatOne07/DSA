class Solution {
    public String removeOccurrences(String s, String part) {
        Stack<Character> st=new Stack<>();
        int m=part.length();
        for(char ch:s.toCharArray()){
            st.push(ch);
            Boolean match=true;
            if(st.size()>=m){
                List<Character> l=new ArrayList<>();
                for(int i=m-1;i>=0;i--){
                    char t=st.peek();
                    st.pop();
                    l.add(t);
                    if(t!=part.charAt(i)){
                        match=false;
                    }
                }
                if(!match){
                    for(int i=l.size()-1;i>=0;i--){
                        st.push(l.get(i));
                    }
                }
            }
        }
        StringBuilder sb=new StringBuilder();
        while(!st.isEmpty()){
            sb.append(st.pop());
        }
        return sb.reverse().toString();

}
}