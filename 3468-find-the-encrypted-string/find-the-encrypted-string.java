class Solution {
    public String getEncryptedString(String s, int k) {
        StringBuilder sb = new StringBuilder();
        int len = s.length();

        for(int i =0;i<len;i++)
        {
         if(i+k>=len)
         {
            int ind=i+k;
            while(ind>=len)
            {
            ind=ind-len;
            }
             sb.append(s.charAt(ind));
         }
         else
         {
            sb.append(s.charAt(i+k));

         }
        }
         return sb.toString();
    }
}