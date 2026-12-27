class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String ch="";
        for(int i =0;i<words.length;i++)
        {
            ch += words[i];
            if(s.equals(ch))
            {
                return true;
            }
        }
        return false;
    }
}