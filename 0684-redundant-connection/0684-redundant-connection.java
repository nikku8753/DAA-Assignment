class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        ArrayList<ArrayList<Integer>> ls=new ArrayList<>();
        //    boolean[] vis=new boolean[edges.length];
        for(int i=0;i<=edges.length;i++){
            ls.add(new ArrayList<>());
        }
        for(int[] edge:edges){
          //  ls.get(edge[0]).add(edge[1]);
            //ls.get(edge[1]).add(edge[0]);
             boolean[] vis=new boolean[edges.length+1];
           // if(vis[edge[0]]==true && vis[edge[1]]==true){
               if(solve(edge[0],edge[1],ls,vis)){
                return new int[]{edge[0],edge[1]};
                }
            
            vis[edge[0]]=true;
            vis[edge[1]]=true;
            ls.get(edge[0]).add(edge[1]);
            ls.get(edge[1]).add(edge[0]);
        }
        // boolean[] vis=new boolean[edges.length];
        // Queue<Integer> q=new LinkedList<>();
return new int[0];
    }
    private boolean solve(int u,int v,ArrayList<ArrayList<Integer>> ls,boolean[] vis){
        if(u==v)return true;
        vis[u]=true;
        
       for(int e:ls.get(u)){
            if(!vis[e]){
                if (solve(e,v,ls,vis)){
                    return true;
                }
            }
        }
        return false;
    }
}