class Solution {
    public int hIndex(int[] citations) {
        Arrays.sort(citations);

        int n = citations.length;

        for (int i = 0; i < n / 2; i++) {
            int temp = citations[i];
            citations[i] = citations[n - 1 - i];
            citations[n - 1 - i] = temp;
        }

        int count = 0;
        int i = 1;

        for( int nums : citations){
            if(nums >= i ){
                count++;
            }
            i++;
        }

        return count;
    }
}