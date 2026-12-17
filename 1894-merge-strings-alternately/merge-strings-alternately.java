class Solution 
{
    public String mergeAlternately(String word1, String word2) 
    {
        char[] result = new char[word1.length() + word2.length()];
        int l1 = 0,l2 = 0,index = 0;
        while(l1 < word1.length() || l2 < word2.length())
        {
            if(l1 < word1.length())
            {
                result[index++] = word1.charAt(l1++);
            }
            if(l2 < word2.length())
            {
                result[index++] = word2.charAt(l2++);
            }
        }
        return new String(result);
    }
}