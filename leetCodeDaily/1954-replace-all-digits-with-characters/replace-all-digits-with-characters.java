class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        int n = s.length();
        for(int i = 0; i < n; i++){
            if(i % 2 == 1){
                int asci = (int)s.charAt(i - 1) + (s.charAt(i) - '0');
                char ch = (char)asci;
                sb.append(ch);
            }
            else{
                sb.append(s.charAt(i));
            }
            
        }
        return sb.toString();
    }
}