class Solution {
    public int trap(int[] height) {
        int l=0;
        int r=height.length-1;
       int leftmax=0;
        int rightmax=0;
        int w=0;
        while(l<r){
            if(height[l]<=height[r]){
                leftmax=Math.max(height[l],leftmax);
                w+=leftmax-height[l];
                l++;
            }
            else{
                rightmax=Math.max(height[r],rightmax);
                w+=rightmax-height[r];
                r--;
            }
        }
        return w;}
       /* int left=0;
        int right=height.length-1;

        int leftMax=0;
        int rightMax=0;
        int water=0;

        while (left<right) {
            if (height[left] < height[right]) {
                if (height[left] >= leftMax) {
                    leftMax = height[left];
                } else {
                    water += leftMax - height[left];
                }
                left++;
            } else {
                if (height[right] >= rightMax) {
                    rightMax = height[right];
                } else {
                    water += rightMax - height[right];
                }
                right--;
            }
        }

        return water;
    }
}*/
    }