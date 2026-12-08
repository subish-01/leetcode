class Solution 
{
    public int minLength(String s) 
    {
        if(s.length() == 1) return 1;
        StringBuilder sb = new StringBuilder();
        for(char ch : s.toCharArray())
        {
            int len = sb.length();
            if(len > 0 && ((ch == 'B' && sb.charAt(len - 1) == 'A') || (ch == 'D' && sb.charAt(len - 1) == 'C')))
            {
                sb.deleteCharAt(len - 1);
            }
            else
            {
                sb.append(ch);
            }
        }
        return sb.length();
    }
}