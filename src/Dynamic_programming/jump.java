// Jump 

// class Solution {
//     public boolean canJump(int[] nums) {
//         int maxfind =0;
//         int n = nums.length;
//         for(int i =0;i<n;i++){
//             if(i>maxfind){
//                 return false;
//             }
//             maxfind = Math.max(maxfind,i+nums[i]);
//         }
//         return true;
//     }
// }

// class Solution {
//     public boolean canJump(int[] nums) {
//         int n = nums.length;
//         Boolean[] dp = new Boolean[n];

//         return memo(nums, 0, dp);
//     }

//     boolean memo(int[] nums, int i, Boolean[] dp) {
//         if (i == nums.length - 1) {
//             return true;
//         }

//         if (dp[i] != null) {
//             return dp[i];
//         }

//         boolean ok = false;

//         for (int j = 1; j <= nums[i] && i + j < nums.length && !ok; j++) {
//             ok = memo(nums, i + j, dp);
//         }

//         dp[i] = ok;
//         return ok;
//     }
// }