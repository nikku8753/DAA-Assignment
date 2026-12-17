class Solution {
    public int[] nextGreaterElements(int[] nums) {
        Stack<Integer> st=new Stack<>();
        int[] ans=new int[nums.length];
        int n=nums.length;
        for(int i=2*nums.length-1;i>=0;i--){
           // st.push(nums[i]);
            while(!st.isEmpty() && st.peek()<=nums[i%n]){
                st.pop();
            }
            if(st.isEmpty()) ans[i%n]=-1;
            else ans[i%n]=st.peek();
            st.push(nums[i%n]);
        }
    return ans;
    }
}