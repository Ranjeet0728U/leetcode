class Solution {
    public String decodeAtIndex(String s, int k) {
        int n = s.length();
        long length = 0;

        for(int i = 0; i < n; i++){
            char ch = s.charAt(i);

            if(ch >= '0' && ch <= '9'){
                length *= (long)(ch - '0');
            }else length++;
        }

        for(int i = n - 1; i >= 0; i--){
            char ch = s.charAt(i);
            
            k = (int)(k % length);
            if(ch >= '0' && ch <= '9'){
                int num = (ch - '0');
                length /= num;
            }
            else {

                if(k == 0) return String.valueOf(ch);
                else length --;
            }
        }

        return "0";
    }
}