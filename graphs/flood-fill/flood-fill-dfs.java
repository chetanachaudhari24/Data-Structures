class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int oldcolor = image[sr][sc];
        int newcolor = color;
        if(oldcolor!=newcolor)
            dfs(image, sr, sc, oldcolor, newcolor);
        return image;
    }

    public void dfs(int[][] image, int r, int c, int oldcolor, int newcolor){
        if(r<0 || c<0 || r>=image.length || c>=image[0].length || image[r][c] != oldcolor)
            return;
        
        image[r][c] = newcolor;
        dfs(image, r+1, c, oldcolor, newcolor);
        dfs(image, r-1, c, oldcolor, newcolor);
        dfs(image, r, c+1, oldcolor, newcolor);
        dfs(image, r, c-1, oldcolor, newcolor);
        
    }
}

// Time Complexity: O(N), where N is the number of pixels in the image. We might process every pixel.
// Space Complexity: O(N), the size of the implicit call stack when calling dfs.