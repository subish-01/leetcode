class Solution 
{
    public int secondHighest(String s) 
    {
        int largest = -1;
        int sec_largest = -1;
        for(int i = 0; i < s.length(); i++)
        {
            char ch = s.charAt(i);
            if(Character.isDigit(ch))
            {
                int digit = ch - '0';
                if(digit > largest)
                {
                    sec_largest = largest;
                    largest = digit;
                }
                else if(digit > sec_largest && digit < largest)
                {
                    sec_largest = digit;
                }
            }
        }
        return sec_largest;
    }
}