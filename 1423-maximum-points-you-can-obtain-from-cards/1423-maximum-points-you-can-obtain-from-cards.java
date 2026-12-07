class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int maxSum = Integer.MIN_VALUE;
        int leftSum = 0;
        int rightSum = 0;
        int leftIndex = 0;
        int rightIndex = cardPoints.length - 1;
        while(leftIndex < k){
            leftSum += cardPoints[leftIndex];
            leftIndex++;
        }
        maxSum = leftSum;
        while((rightIndex >= cardPoints.length - k) && (leftIndex >= 0)){
            leftIndex--;
            leftSum -= cardPoints[leftIndex];
            rightSum += cardPoints[rightIndex];
            rightIndex--;
            maxSum = Math.max(maxSum, leftSum + rightSum);
        }
        return maxSum;
    }
}