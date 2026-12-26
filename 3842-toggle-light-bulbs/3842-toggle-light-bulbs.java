class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> st = new HashSet<>();
        List<Integer> onBulb = new ArrayList<>();

        for(int bulb : bulbs){
            if(st.contains(bulb)){
                st.remove(bulb);
            }
            else{
                st.add(bulb);
            }
        }

        for(int bulb : st){
            onBulb.add(bulb);
        }
        Collections.sort(onBulb);

        return onBulb;
    }
}