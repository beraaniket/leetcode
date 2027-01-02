class Solution {
    public int secondHighest(String s) {
        int n = s.length();
        int max = Integer.MIN_VALUE;
        int smax = max;
        for(int i = 0; i < n; i++){
            char ch = s.charAt(i);
            if(Character.isDigit(ch)){
                int digit = ch - '0';
                if(digit > max){
                    smax = max;
                    max = digit;
                }
                else if(digit < max && digit > smax){
                    smax = digit;
                }
            }
        }
        return smax == Integer.MIN_VALUE ? -1 : smax;
    }
}