class Solution {
    public int maxDifference(String s) {
        HashMap<Character,Integer> mp = new HashMap<>();
int oddf=Integer.MIN_VALUE;
int evenf=Integer.MAX_VALUE;
        for(int i =0;i<s.length();i++)
        {
            char c = s.charAt(i);
            if(mp.containsKey(c))
            {
                mp.put(c,mp.get(c)+1);
            }
            else
            {
                mp.put(c,1);
            }
        }
for(int v:mp.values())
{
    if(v%2==0)
    {
        evenf = Math.min(evenf,v);
        
    }
    else
    {
        oddf=Math.max(oddf,v);
    }
}
return oddf-evenf;
    }
}