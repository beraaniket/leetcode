class Solution {
    public int minDeletion(String s, int k) {
        int n = s.length();
        int[] count = new int[26];
        for(int i = 0; i < n; i++){
            char ch = s.charAt(i);
            count[ch - 'a']++;
        }
        int distinct = 0;
        for(int i = 0;i < 26; i++){
            if(count[i] > 0){
                distinct++;
            }
        }
        int d = distinct - k;
        if(d <= 0)
            return 0;
        int result = 0;
        Arrays.sort(count);
        for(int i = 0; i < 26 && d > 0; i++){
            if(count[i] > 0){
                result += count[i];
                d--;
            }
        }
        return result;
    }
}