class Solution {
    public int trap(int[] height) {
 
        int front = 0;
        int rear = height.length - 1;
        
        int maxFront = height[front];
        int maxRear = height[rear];

        int maxVolume = 0;

        while (front < rear) {
            if (maxFront < maxRear) {
                if (height[front] < maxFront) {
                    maxVolume += maxFront - height[front];
                }
                front++;
                maxFront = Math.max(height[front], maxFront);
            } else {
                if (height[rear] < maxRear) {
                    maxVolume += maxRear - height[rear];
                }
                rear--;
                maxRear = Math.max(height[rear], maxRear);
            }
        }
       
        return maxVolume;
        
    }
}
