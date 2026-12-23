class Solution {
    public int minDeletion(String s, int k) {
        Map<Character, Integer> mp = new HashMap<>();

        int n = s.length();
        

        for(int i = 0; i < n; i++){
            char ch = s.charAt(i);
            mp.put(ch, mp.getOrDefault(ch, 0) + 1);
        }

        List<Integer> freq = new ArrayList<>(mp.values());
        Collections.sort(freq);

        int distinct = freq.size();
        int delete = 0;

        for(int i = 0;  distinct > k; i++){
            delete += freq.get(i);
            distinct--;
        }


        return delete;
    }
}