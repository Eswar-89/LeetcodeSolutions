class Solution {
    public int maxCount(int m, int n, int[][] ops) {
        int len = ops.length;
        if(len == 0) return m*n;
        
        int minrow = Integer.MAX_VALUE;
        int mincol = Integer.MAX_VALUE;

        for(int i = 0;i<len;i++){
            int a = ops[i][0];
            int b = ops[i][1];

            minrow = Math.min(minrow , a);
            mincol = Math.min(mincol , b);
        }

        return minrow * mincol ;
    }
}