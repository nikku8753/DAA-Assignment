class Solution {
    public int findLongestChain(int[][] pairs) {
        /*Arrays.sort(pairs,(a,b)->{
            if(a[0]==b[1]) return a[1]-b[1];
            
            return a[0]-b[0];});
        int count=1;
        for(int i=0;i<pairs.length-1;i++){
           if(pairs[i][1]<pairs[i+1][0])count++;
                    }*/
        Arrays.sort(pairs,(a,b)->a[1]-b[1]);
        int count=0;int i=0,n=pairs.length;
        while(i<n){
            count++;
            int ce=pairs[i][1];
            while(i<n && pairs[i][0]<=ce)i++;
        }

        return count;
    }
}