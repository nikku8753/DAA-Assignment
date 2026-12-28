class Solution {
    public boolean isBipartite(int[][] graph) {
        int[] color=new int[graph.length];
        for(int i=0;i<graph.length;i++){
            if(color[i]==0&& !solve(color,1,i,graph))
            return false;
    
    }
    return true;
}
    private boolean solve(int[] clr,int cur,int i,int[][] graph){
        if(clr[i]!=0){
            return clr[i]==cur;
        }
        clr[i]=cur;
        for(int m:graph[i]){
            if(!solve(clr,-cur,m,graph)){
                return false;
            }
        }
        return true;
    } 
}