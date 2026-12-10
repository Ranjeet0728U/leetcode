class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        int m = operations.length;

        Map<Integer, Integer> mp = new HashMap<>();

        for(int i = 0; i < n; i++){
            mp.put(nums[i], i);
        }

        for(int i = 0; i < m; i++){

            if(mp.containsKey(operations[i][0])) {
                int idx = mp.get(operations[i][0]);
                nums[idx] = operations[i][1];
                mp.put(operations[i][1], idx);
            }
        }
        return nums;
    }
}