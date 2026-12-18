class Solution {
    public int sumSubarrayMins(int[] arr) {
       int[] left=new int[arr.length];
       int[] right=new int[arr.length];
       Stack<Integer> st=new Stack<>();
       for(int i=0;i<arr.length;i++){
        while(!st.isEmpty() && arr[st.peek()]>arr[i]){
            st.pop();
        }
        if(st.isEmpty()) left[i]=i+1;
        else{ left[i]=i-st.peek();}
        st.push(i);
       } 
       st.clear();
       for(int i=arr.length-1;i>=0;i--){
        while(!st.isEmpty() && arr[st.peek()]>=arr[i]){
            st.pop();
        }
        if(st.isEmpty())right[i]=arr.length-i;
        else right[i]=st.peek()-i;
        st.push(i);
       }int mod=1000000007;
       long ans=0;
       for(int i=0;i<arr.length;i++){
        ans=(ans+(long)left[i]*right[i]*arr[i])%mod;
       }
       return (int)ans;
    }
}