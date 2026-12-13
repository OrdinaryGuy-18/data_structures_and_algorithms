class Solution {
    public String replaceDigits(String s) {
        StringBuilder ans=new StringBuilder();
        for(int idx=0;idx<s.length();idx++){
            if(idx%2==0) ans.append(s.charAt(idx));
            else ans.append((char)(s.charAt(idx-1)+(int)(s.charAt(idx)-'0')));
        }
        return ans.toString();
    }
}