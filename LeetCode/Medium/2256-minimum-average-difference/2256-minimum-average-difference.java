class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long mini = Integer.MAX_VALUE;
        int miniInd = 0;
        long preSum = 0;
        long postSum = 0;
        for (int x : nums) postSum += x;    
        for (int i = 0; i < n; i++) {
            preSum += nums[i];              
            postSum -= nums[i];            
            long rightAvg = (i == n - 1) ? 0 : postSum / (n - 1 - i);   
            long avgDiff = Math.abs(preSum / (i + 1) - rightAvg);
            if (avgDiff < mini) {         
                mini = avgDiff;
                miniInd = i;
            }
        }
        return miniInd;
    }
}