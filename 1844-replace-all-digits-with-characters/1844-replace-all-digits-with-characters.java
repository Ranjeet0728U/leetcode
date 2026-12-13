class Solution {
    public String replaceDigits(String s) {
        int n = s.length();

        StringBuilder sb = new StringBuilder();
        sb.append(s.charAt(0));

        for(int i = 1; i < n; i++){
            char ch = s.charAt(i);

            if(ch >= '0' && ch <= '9' ){
                char prevChar = s.charAt(i - 1);

                int num = ch - '0';

                ch = (char)(prevChar + num);
            }
            sb.append(ch);
        }

        return sb.toString();
    }
}