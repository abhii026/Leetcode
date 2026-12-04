class Solution {
    public int firstMatchingIndex(String s) {
        int i=0;
        int l=s.length()-1;
        while(i<=l){
            if(s.charAt(i)==s.charAt(l)){
                return i;
            }
            else{
                i++;
                l--;
            }
        }
        return -1;
    }
}