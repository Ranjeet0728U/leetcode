class Solution {
    public int secondHighest(String s) {
        Set<Integer> st = new HashSet<>();
        int n = s.length();

        for(char ch : s.toCharArray()){
            if(ch >= '0' && ch <= '9'){
                st.add( ch - '0' );
            }
        }

        int high = -1;
        int secHigh = -1;

        for(int num : st){
            if(high < num){
                secHigh = high;
                high = num;
            }
        }

        return secHigh;
    }
}