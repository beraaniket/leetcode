class Solution {
    public String resultingString(String s) {
        StringBuilder result = new StringBuilder();
        for(int i = 0; i < s.length(); i++){
            if(result.length() > 0){
                int diff = Math.abs(result.charAt(result.length() - 1) - s.charAt(i));
                if(diff == 1 || diff == 25){
                    result.deleteCharAt(result.length() - 1);
                    continue;
                }
            }
            result.append(s.charAt(i));
        }
        return result.toString();
    }
}