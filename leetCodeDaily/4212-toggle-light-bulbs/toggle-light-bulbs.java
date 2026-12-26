class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> result = new ArrayList<>();

        for (int bulb : bulbs) {
            if(!result.contains(bulb)){
                result.add(bulb);
            }else{
                result.remove(Integer.valueOf(bulb));
            }
        }
        Collections.sort(result);
        return result;
    }
}