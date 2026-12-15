class Solution {
    public int trap(int[] height) {

        int n = height.length;

        // Left Maximum Array
        int leftsub[] = new int[n];
        leftsub[0] = height[0];

        for(int i = 1; i < n; i++) {
            leftsub[i] = Math.max(leftsub[i-1], height[i]);
        }

        // Right Maximum Array
        int rightsub[] = new int[n];
        rightsub[n-1] = height[n-1];

        for(int i = n-2; i >= 0; i--) {
            rightsub[i] = Math.max(rightsub[i+1], height[i]);
        }

        // Calculate Trapped Water
        int trappedwater = 0;

        for(int i = 0; i < n; i++) {
            int waterlevel = Math.min(leftsub[i], rightsub[i]);
            trappedwater += waterlevel - height[i];
        }

        return trappedwater;
    }
}