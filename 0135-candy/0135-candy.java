class Solution {
    public int candy(int[] ratings) {
        int sum = 1;
        int i = 1;
        while(i < ratings.length){
            //if curve is flat or straight line
            if(ratings[i] == ratings[i - 1]){
                sum = sum + 1;
                i++;
                continue;
            }

            //if the curve is increasing
            int peak = 1;
            while(i < ratings.length && ratings[i] > ratings[i - 1]){
                peak = peak + 1;
                sum = sum + peak;
                i++;
            }

            //if the curve is decreasing
            int down = 1;
            while(i < ratings.length && ratings[i] < ratings[i - 1]){
                sum = sum + down;
                down++;
                i++;
            }

            if(down > peak){
                sum = sum + (down - peak);
            }
        }
        return sum;
    }
}