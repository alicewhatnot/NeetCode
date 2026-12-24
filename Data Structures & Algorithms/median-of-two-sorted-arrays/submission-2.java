class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int[] shorter = nums1.length <= nums2.length ? nums1 : nums2;
        int[] longer = nums1.length <= nums2.length ? nums2 : nums1;

        int total = shorter.length + longer.length;
        int half = (total + 1) / 2;

        int l = 0;
        int r = shorter.length;

        while (l <= r) {
            int shortCount = l + (r - l) / 2;
            int longCount = half - shortCount;

            int shortL = shortCount > 0 ? shorter[shortCount - 1] : Integer.MIN_VALUE;
            int shortR = shortCount < shorter.length ? shorter[shortCount] : Integer.MAX_VALUE;
            int longL = longCount > 0 ? longer[longCount - 1] : Integer.MIN_VALUE;
            int longR = longCount < longer.length ? longer[longCount] : Integer.MAX_VALUE;

            if (shortL <= longR && longL <= shortR) {
                if (total % 2 != 0) {
                    return Math.max(shortL, longL);
                }
                return (Math.max(shortL, longL) + Math.min(shortR, longR)) / 2.0;
            } else if (shortL > longR) {
                r = shortCount - 1; // took too many from shorter
            } else {
                l = shortCount + 1; // took too few from shorter
            }
        }

        return -1;
    }
}