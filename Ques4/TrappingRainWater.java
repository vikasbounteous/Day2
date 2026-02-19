package Ques4;
// Task: Given $n$ non-negative integers representing an elevation map where the width of each bar is 1, 
// compute how much water it can trap after raining. 
// Example: [0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1] traps 6 units of water. 
public class TrappingRainWater {
    public static void main(String[] args) {
        int[] height = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};
        int trappedWater = trap(height);
        System.out.println("Trapped water: " + trappedWater);
    }

    
    private static int trap(int[] height) {
        int n = height.length;
        int res = 0;
        int lmax[]=new int[n];
        int rmax[]= new int[n];

        lmax[0]= height[0];
        for(int i=1; i<n; i++){
            lmax[i] = Math.max(height[i], lmax[i-1]);
        }

        rmax[n-1]=height[n-1];
        for(int i=n-2; i>=0; i--){
            rmax[i]=Math.max(height[i], rmax[i+1]);
        }

        for(int i=1; i<n-1; i++){
            res += (Math.min(lmax[i],rmax[i])-height[i]);
        }
        return res;
        
    }
}


