class Solution {
    public int subarraysWithKDistinct(int[] nums, int k) {
        return answer(nums, k) - answer(nums, k - 1);
    }
    public int answer(int[] nums, int k){
        if(k < 0) return 0;
        int left = 0;
        int right = 0;
        int count = 0;
        HashMap<Integer, Integer> hm = new HashMap<>();
        while(right < nums.length){
            hm.put(nums[right], hm.getOrDefault(nums[right], 0) + 1);
            while(hm.size() > k){
                int val = hm.get(nums[left]);
                if(val <= 1){
                    hm.remove(nums[left]);
                }
                else{
                    hm.put(nums[left], val - 1);
                }
                left++;
            }
            count = count + (right - left + 1);
            right++;
        }
        return count;
    }
}