class Solution {
    public int minimumAverageDifference(int[] nums) {
        long sum = 0;
        int n = nums.length;

        for(int num : nums){
            sum += num;
        }
        long[] minValArr = new long[]{Long.MAX_VALUE, Long.MAX_VALUE};
        
        long stSum = 0;

        for(int i = 0; i < n; i++){
            sum -= (long)nums[i];
            stSum += nums[i];
            int totalEle = n - i - 1;
            long div = stSum / (i + 1);

            long endAvg = 0;
            if(totalEle != 0){
                endAvg =  sum / totalEle;
            }
            long val = Math.abs(div - endAvg);

            if(val < minValArr[1]){
                minValArr[0] = (long)i;
                minValArr[1] = val;
            }
        }
        return (int)minValArr[0];

    }
}