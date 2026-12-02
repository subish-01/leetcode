class Solution 
{
    public int maximalRectangle(char[][] matrix) 
    {
        int row = matrix.length;
        int cols = matrix[0].length;
        int[] heights = new int[cols];
        int max_area = 0;
        for(int i = 0; i < row; i++)
        {
            for(int j = 0; j < cols; j++)
            {
                if(matrix[i][j] == '1')
                {
                    heights[j] += 1;
                }
                else
                {
                    heights[j] = 0;
                }
            }
            max_area = Math.max(max_area,LargestRectangle(heights));
        }
        return max_area;
    }
    public int LargestRectangle(int[] heights)
    {
        int n = heights.length;
        int max_area = 0;
        Deque<Integer> stack = new ArrayDeque<>();
        for(int i = 0; i <= n; i++)
        {
            int h = (i == n) ? 0 : heights[i];
            while(!stack.isEmpty() && h < heights[stack.peek()])
            {
                int height = heights[stack.pop()];
                int width = (stack.isEmpty()) ? i : i - stack.peek() - 1;
                max_area = Math.max(max_area,height * width);
            }
            stack.push(i);
        }
        return max_area;
    }
}