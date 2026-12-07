class Solution {
    public int lengthOfLongestSubstring(String s) {
        if(s.length() == 0) return 0;
        if(s.length() == 1) return 1;
        HashMap<Character, Integer> hm = new HashMap<>();
        int left = 0;
        int right = 0;
        int n = s.length();
        int maxLen = Integer.MIN_VALUE;
        while(right < n && left <= right){
            if(hm.containsKey(s.charAt(right)) && hm.get(s.charAt(right)) >= left){
                left = hm.get(s.charAt(right)) + 1;
                hm.put(s.charAt(right), right);
            }
            else{
                hm.put(s.charAt(right), right);
            }
            int len = right - left + 1;
            maxLen = Math.max(maxLen, len);
            right++;
        }
        return maxLen;
    }
}