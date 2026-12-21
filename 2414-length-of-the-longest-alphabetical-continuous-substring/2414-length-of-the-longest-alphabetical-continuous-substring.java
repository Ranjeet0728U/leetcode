class Solution {
    public int longestContinuousSubstring(String s) {
        

        int n = s.length();
        if(n <= 1) return n;

       int count = 1;
       int max = 1;

        for(int i = 1; i < n; i++){
            char prev = s.charAt(i - 1);
            char curr = s.charAt(i);

            if((int)(curr - prev) == 1) 
                count++;
            else{
                count = 1;
            }
            max = Math.max(count, max);
        }

        return max;
    }
}