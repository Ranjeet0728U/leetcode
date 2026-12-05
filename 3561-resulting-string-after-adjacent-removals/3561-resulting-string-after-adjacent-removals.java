class Solution {
    public String resultingString(String s) {

        Stack<Character> st = new Stack<>();
        int n = s.length();

        for(int i = 0; i < n; i++){
            char ch = s.charAt(i);
            if(!st.isEmpty()){
                int tidx = (st.peek() - 'a' + 1) % 26;
                int lidx = (ch - 'a' + 1) % 26;
                int subs = Math.abs(tidx - lidx);

                if(subs == 1 || subs == 25){
                    st.pop();
                }else{
                    st.push(ch);
                }
            }else{
                st.push(ch);
            }
        }

        StringBuilder sb = new StringBuilder("");
        while(!st.isEmpty()){
            sb.append(st.pop());
        }

        return sb.reverse().toString();
    }
}