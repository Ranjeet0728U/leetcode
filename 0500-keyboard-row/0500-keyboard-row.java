class Solution {
    public String[] findWords(String[] words) {
        List<Set<Character>> li = new ArrayList<>();
        List<String> result = new ArrayList<>();

        String[] keyBoard = new String[]{"qwertyuiopQWERTYUIOP", "asdfghjklASDFGHJKL", "zxcvbnmZXCVBNM"};

        for(String keys: keyBoard){
            Set<Character> st = new HashSet<>();
            for(char ch : keys.toCharArray()){
                st.add(ch);
            }
            li.add(st);
        }

        for(String word : words){
            char[] charArr = word.toCharArray();

            for(int i = 0; i < li.size(); i++){

                Set<Character> st = li.get(i);
                boolean check = true;
                for(char ch : charArr){
                    if(!st.contains(ch)){
                        check = false;
                        break;
                    }
                }
                if(check){
                    result.add(word);
                    break;
                }
            }
        }
        String[] resulting = new String[result.size()];
        int i = 0;

        for(String word : result){
            resulting[i] = word;
            i++;
        }

        return resulting;
    }
}