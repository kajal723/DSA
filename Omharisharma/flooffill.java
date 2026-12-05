class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        if(image[sr][sc]==color)return image;
        int[] dr={1,-1,0,0};
        int[] dc={0,0,1,-1};
        Queue<int[]> qe=new LinkedList<>();
        qe.add(new int[] {sr,sc});
        int old=image[sr][sc];
        image[sr][sc]=color;
        while(!qe.isEmpty()){
            int[] curr=qe.poll();
            int r=curr[0];
            int c= curr[1];
            for(int i=0;i<4;i++){
                int nr=r+dr[i];
                int nc=c+dc[i];
                if(nr>=0&&nc>=0&&nr<image.length&&nc<image[0].length&&image[nr][nc]==old){
                    qe.add(new int[]{nr,nc});
                    image[nr][nc]=color;
                }
            }
        }
        return image;
    }
}
