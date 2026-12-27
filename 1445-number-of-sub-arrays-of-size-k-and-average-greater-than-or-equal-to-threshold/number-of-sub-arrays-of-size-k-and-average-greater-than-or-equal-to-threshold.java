class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int nom=0;
        float avg=0;
        for(int i =0;i<k;i++)
        {
            avg = avg + (float)arr[i]/k;
        }
        if(avg>=threshold)
        {
            nom++;
        }
        for(int i =1;i<arr.length-k+1;i++)
        {
            avg = avg - (float)arr[i-1]/k + (float)arr[i+k-1]/k;
            if(avg>=threshold)
            {
                nom++;
            }
        }
        return nom;
    }
}