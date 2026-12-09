class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        return answer(nums, k) - answer(nums, k - 1);
    }
    public int answer(int[] nums, int k){
        if(k < 0) return 0;
        int left = 0;
        int right = 0;
        int oddCount = 0;
        int count = 0;
        while(right < nums.length){
            if((nums[right] & 1) == 1){ // nums[right] is odd
                oddCount++;
            }
            while(oddCount > k){
                if((nums[left] & 1) == 1){ // nums[left] is odd
                    oddCount--;
                }
                left++;
            }
            count = count + (right - left + 1);
            right++;
        }
        return count;
    }
}