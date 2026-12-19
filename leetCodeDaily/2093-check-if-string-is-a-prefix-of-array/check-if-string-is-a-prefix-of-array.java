class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();
        int n = s.length();

        int i = 0;
        while(sb.length() < n && i < words.length){
            sb.append(words[i]);
            i++;
        }
        return s.equals(sb.toString());
    }
}