class Solution {
    public String resultingString(String s) {
        int n=s.length();
        Stack<Character> st= new Stack<>();
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<n; i++){
            char ch=s.charAt(i);
            if(st.isEmpty()){
                st.push(ch);
            }
            else{
                char top=st.peek();
                 
                if( isCircularAdjacent(top,ch)){
                    st.pop();
                }
                else{
                    st.push(ch);
                }
            }
        }
        for(char c: st){
            sb.append(c);
        }
        String str = sb.toString();
        return str;
    }
    static boolean isCircularAdjacent(char a, char b) {
    int diff = Math.abs(a - b);
    return diff == 1 || diff == 25;
    }
}