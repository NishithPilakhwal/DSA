class Solution {
    public int daysreq(int weights[], int cap) {
        int loda = 0;
        int doys = 1;
        for (int i = 0; i < weights.length; i++) {
            if (weights[i] + loda <= cap) {
                loda += weights[i];
            } else {
                doys++;
                loda = weights[i];
            }
        }
        return doys;
    }

    public int shipWithinDays(int[] weights, int days) {
        int maxweighttocarry = 0;
        int sum = 0;
        for (int i = 0; i < weights.length; i++) {
            maxweighttocarry = Math.max(maxweighttocarry, weights[i]);
            sum += weights[i];

        }
        int low = maxweighttocarry;
        int high = sum;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int checkans = daysreq(weights, mid);
            if (checkans <= days) {
             high= mid - 1;
            } else {
                low = mid+1;
            }
        }
        return low;
    }
}