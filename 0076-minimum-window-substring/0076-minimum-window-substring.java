class Solution {
    public String minWindow(String s, String t) {
        HashMap<Character, Integer> hm = new HashMap<>();
        int left = 0;
        int right = 0;
        int startIndex = -1;
        int minLen = Integer.MAX_VALUE;
        int count = 0;
        for(int i = 0; i < t.length(); i++){
            hm.put(t.charAt(i), hm.getOrDefault(t.charAt(i), 0) + 1);
        }
        while(right < s.length()){
            if(hm.getOrDefault(s.charAt(right), 0) > 0){
                count++;
            }
            hm.put(s.charAt(right), hm.getOrDefault(s.charAt(right), 0) - 1);
            while(count == t.length()){
                if(right - left + 1 < minLen){
                    minLen = right - left + 1;
                    startIndex = left;
                }
                hm.put(s.charAt(left), hm.get(s.charAt(left)) + 1);
                if(hm.getOrDefault(s.charAt(left), 0) > 0){
                    count--;
                }
                left++;
            }
            right++;
        }
        if(startIndex == -1) return "";
        return s.substring(startIndex, startIndex + minLen);
    }
}