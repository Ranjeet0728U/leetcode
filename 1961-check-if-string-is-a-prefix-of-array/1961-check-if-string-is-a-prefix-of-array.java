class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = words.length;

        String st = "";

        for(int i = 0; i < n; i++){
            st += words[i];
            if(s.equals(st)) return true;
        }

        return false;
    }
}