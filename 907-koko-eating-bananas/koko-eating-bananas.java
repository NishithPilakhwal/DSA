class Solution {
    public long hourstook(int[] poles,long sped)
    {
        long hr=0;
        for(int i =0;i<poles.length;i++)
        {
            if(sped>=poles[i])
            {
                hr++;
            }
            else if(poles[i]%sped==0)
            {
                hr +=poles[i]/sped;
            }
            else
            {
                hr +=poles[i]/sped +1;
            }
        }
        return hr;
    }
    public int minEatingSpeed(int[] piles, int h) {
        long banphr =0;
        for(int i =0;i<piles.length;i++)
        {
            banphr= Math.max(banphr,piles[i]);

        }
        long low=1;
        long high = banphr;
       while(low <=high)
       {
        long mid = low + (high-low)/2;
        long k=hourstook(piles,mid);
        if(k<=h)
      {
        high =mid-1;
      }
      else
      {
        low = mid+1;
      }
       }
       return (int)low;

    }
}