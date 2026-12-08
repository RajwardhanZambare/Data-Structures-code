class Solution {
    public int characterReplacement(String s, int k) {
        int left = 0;
        int right = 0;
        int maxLen = 0;
        HashMap<Character, Integer> hm = new HashMap<>();
        while(right < s.length()){
            hm.put(s.charAt(right), hm.getOrDefault(s.charAt(right), 0) + 1);
            int currLen = right - left + 1;
            int maxFreq = getMaxFreq(hm);
            if(currLen - maxFreq <= k){
                maxLen = Math.max(maxLen, currLen);
            }
            else{
                while((right - left + 1) - getMaxFreq(hm) > k){
                    int val = hm.get(s.charAt(left));
                    if(val > 1){
                        hm.put(s.charAt(left), val - 1);
                    }
                    else{
                        hm.remove(s.charAt(left));
                    }
                    left++;
                }
            }
            maxLen = Math.max(maxLen, right - left + 1);
            right++;
        }
        return maxLen;
    }
    public int getMaxFreq(HashMap<Character, Integer> hm){
        int maxCount = Integer.MIN_VALUE;
        for(Map.Entry<Character, Integer> e : hm.entrySet()){
            int count = e.getValue();
            maxCount = Math.max(maxCount, count);
        }
        return maxCount;
    }
}