class Solution {
    public int longestOnes(int[] nums, int k) {
        int left = 0;
        int right = 0;
        int noOfZeroes = 0;
        int maxLen = Integer.MIN_VALUE;
        int n = nums.length;
        while(right < n){
            if(nums[right] == 0){
                noOfZeroes++;
            }
            if(noOfZeroes > k){
                if(nums[left] == 0){
                    noOfZeroes--;
                }
                left++;
            }
            if(noOfZeroes <= k){
                int len = right - left + 1;
                maxLen = Math.max(maxLen, len);
            }
            right++;
        }
        return maxLen;
    }
}