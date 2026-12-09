class Solution {
    public int numberOfSubstrings(String s) {
        HashMap<Character, Integer> hm = new HashMap<>();
        hm.put('a', -1);
        hm.put('b', -1);
        hm.put('c', -1);
        int count = 0;
        for(int i = 0; i < s.length(); i++){
            hm.put(s.charAt(i), i); // char s[i] was last seen on index i
            if(allCharFound(hm)){
                int lowIndex = firstFoundCharIndex(hm);
                count = count + lowIndex + 1;
            }
        }
        return count;
    }
    public int firstFoundCharIndex(HashMap<Character, Integer> hm){
        int min = Integer.MAX_VALUE;
        for(Integer val : hm.values()){
            if(val < min){
                min = val;
            }
        }
        return min;
    }
    public boolean allCharFound(HashMap<Character, Integer> hm){
        for(Integer val : hm.values()){
            if(val < 0){
                return false;
            }
        }
        return true;
    }
}