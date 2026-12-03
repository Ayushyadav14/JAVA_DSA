// class Solution {

//     public int maxProduct(int[] nums) {
//         return tab(nums);
//     }

//     int tab(int[] nums) {

//         int n = nums.length;

//         long[] hi = new long[n];
//         long[] lo = new long[n];

//         hi[0] = lo[0] = nums[0];

//         long ans = hi[0];

//         for (int i = 1; i < n; i++) {

//             long x = nums[i];

//             hi[i] = Math.max(x,
//                     Math.max(x * hi[i - 1], x * lo[i - 1]));

//             lo[i] = Math.min(x,
//                     Math.min(x * hi[i - 1], x * lo[i - 1]));

//             ans = Math.max(ans, hi[i]);
//         }

//         return (int) ans;
//     }
// }