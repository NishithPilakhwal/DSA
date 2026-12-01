class Solution {
    public String mapWordWeights(String[] words, int[] weights) {
        StringBuilder sb = new StringBuilder();
        
        int c=0;
        int sum=0;
        for(int i=0;i<words.length;i++ )
        {
            for(int j=0;j<words[i].length();j++)
            {
                sum+=weights[(int)(words[i].charAt(j)-'a')];
            }
            sb.append((char)(122-sum%26));
            sum=0;
        }
        return sb.toString();

    }
}