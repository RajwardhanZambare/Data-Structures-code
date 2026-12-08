class Solution {
    public int minimumBuckets(String hamsters) {
        if(hamsters.length() == 1){
            return hamsters.charAt(0) == 'H' ? -1 : 0;
        }
        int i = 0;
        int count = 0;
        int[] buckets = new int[hamsters.length()];
        while(i < hamsters.length() && hamsters.charAt(i) != 'H'){
            i++;
        }
        if(i == hamsters.length()){
            return 0;
        }
        while(i < hamsters.length()){
            if(hamsters.charAt(i) != 'H' || buckets[i] == 1){
                i++;
                continue;
            }
            if(i > 0 && buckets[i - 1] == 1){
                i++;
                continue;
            }
            if(i + 1 < hamsters.length() && hamsters.charAt(i + 1) != 'H'){
                buckets[i + 1] = 1;
                count++;
            }
            else if(i > 0 && hamsters.charAt(i - 1) != 'H'){
                if(buckets[i - 1] == 0){
                    buckets[i - 1] = 1;
                    count++;
                }
            }
            else{
                return -1;
            }
            i++;
        }
        return count;
    }
}