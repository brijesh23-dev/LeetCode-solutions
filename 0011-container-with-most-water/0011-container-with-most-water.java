class Solution {
    public int maxArea(int[] height) {
        int n = height.length;
        int maxArea = 0;
        int left  = 0;
        int right = n-1;
        while(left<right){
            int h = Math.min(height[left],height[right]);
            int w = right - left;
            int area = h * w;
            maxArea = Math.max(area,maxArea);
            //shift pillor which is smaller
            //if we shift bigger pillor area always remain smaller i.e h of smaller * diff between pillor.
            if(height[left]<height[right]){
                left++;
            }else{
                right--;
            }
        }
        return maxArea;
    }
}