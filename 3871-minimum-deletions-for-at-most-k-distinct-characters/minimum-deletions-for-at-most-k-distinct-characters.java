class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> mp = new HashMap<>();
int un=0;
int req=0;
        for(int i =0;i<s.length();i++)
        {
       if(mp.containsKey(s.charAt(i)))
       {
        mp.put(s.charAt(i),mp.get(s.charAt(i))+1);
       }
       else
       {
        mp.put(s.charAt(i),1);
        un++;

       }
        }
       for(int i =0;i<un-k;i++)
       {
        int min = Integer.MAX_VALUE;
        char pa = 'a';
        for(char p:mp.keySet()){
 if(mp.get(p)<min)
 {
    min = mp.get(p);
    pa = p;
 }

        }
        req +=min;
        mp.remove(pa);
       
       }
       return req;
        
        

    }
}