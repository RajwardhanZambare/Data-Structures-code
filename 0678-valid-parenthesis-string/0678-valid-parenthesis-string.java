class Solution {
    public boolean checkValidString(String s) {
        if(s.charAt(0) == ')') return false;
        int min = 0;
        int max = 0;
        for(char ch : s.toCharArray()){
            if(ch == '('){
                min++;
                max++;
            }
            else if(ch == ')'){
                min--;
                max--;
            }
            else{
                min--;
                max++;
            }
            if(min < 0) min = 0;
            if(max < 0) return false;
        }
        return min == 0 ? true : false;
    }
}