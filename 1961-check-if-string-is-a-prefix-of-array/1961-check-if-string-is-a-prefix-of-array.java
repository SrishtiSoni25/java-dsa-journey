class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int j=0;
        for(String str:words){
            for(int x=0;x<str.length();x++){
                if(j==s.length() || str.charAt(x)!=s.charAt(j)){
                    return false;
                }
                j++;
            }
            if(j==s.length()) return true;
        }
        return false;
    }
}