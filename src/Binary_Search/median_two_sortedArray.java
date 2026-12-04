// Binary Search O(nXm)

// class Solution {
//     public double findMedianSortedArrays(int[] nums1, int[] nums2) {
//         int m = nums1.length;
//         int n = nums2.length;

//         int[] merged = new int[m+n];
//         int i =0,k=0,j=0;

//         while(i<m & j<n){
//             if(nums1[i]<nums2[j]){
//                 merged[k++] = nums1[i++];
//             }else{
//                 merged[k++] = nums2[j++];
//             }
//         }
//         while (i < m) merged[k++] = nums1[i++];
//         while (j < n) merged[k++] = nums2[j++];

//         int total = m+n;
//         int mid = total/2;
//         if(total % 2 == 1) return merged[mid];
//         return ((long) merged[mid - 1] + merged[mid]) / 2.0;
//     }
// }


// Partition Binary search Method

// class Solution {
//     public double findMedianSortedArrays(int[] nums1, int[] nums2) {

//         int[] small = nums1.length < nums2.length ? nums1 : nums2;
//         int[] large = nums1.length < nums2.length ? nums2 : nums1;

//         int total = nums1.length + nums2.length;

//         int low = 0, high = small.length;

//         while (low <= high) {

//             int mid1 = (low + high) / 2;
//             int mid2 = (total + 1) / 2 - mid1;

//             int l1 = mid1 == 0 ? Integer.MIN_VALUE : small[mid1 - 1];
//             int r1 = mid1 == small.length ? Integer.MAX_VALUE : small[mid1];

//             int l2 = mid2 == 0 ? Integer.MIN_VALUE : large[mid2 - 1];
//             int r2 = mid2 == large.length ? Integer.MAX_VALUE : large[mid2];

//             if (l1 <= r2 && l2 <= r1) {

//                 if (total % 2 == 0) {
//                     return (Math.max(l1, l2) + Math.min(r1, r2)) / 2.0;
//                 } else {
//                     return Math.max(l1, l2);
//                 }

//             } else if (l1 > r2) {
//                 high = mid1 - 1;
//             } else {
//                 low = mid1 + 1;
//             }
//         }

//         return 0.0;
//     }
// }
