class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int[] longer = nums1.length > nums2.length ? nums1 : nums2;
        int[] shorter = nums1.length > nums2.length ? nums2 : nums1;

        int total = longer.length + shorter.length;
        int half = total / 2;

        int l = 0;
        int r = shorter.length - 1;

        while (true) {
            int shortM = l + ((r - l) >> 1);
            int longM = half - shortM - 2;

            int shortL = shortM >= 0 ? shorter[shortM] : Integer.MIN_VALUE;
            int shortR = shortM + 1 < shorter.length ? shorter[shortM + 1] : Integer.MAX_VALUE;

            int longL = longM >= 0 ? longer[longM] : Integer.MIN_VALUE;
            int longR = longM + 1 < longer.length ? longer[longM + 1] : Integer.MAX_VALUE;

            if (shortL <= longR && longL <= shortR) {
                if (total % 2 == 0) {
                    return (Math.max(shortL, longL) + Math.min(shortR, longR)) / 2.0;
                }
                return Math.min(shortR, longR);
            } else if (shortL > longR) {
                r = shortM - 1;
            } else {
                l = shortM + 1;
            }
        }
    }
}