// Recursive approach 

// 


// Memoization approach 


// class Solution {
//     private static final int MOD = 1_000_000_007;
//     private long[][] memo;

//     public int countVowelPermutation(int n) {
//         memo = new long[n][5];
//         for(long[] row: memo){
//             Arrays.fill(row,-1);
//         }
//         long total =0;

//         for(char c: new char[]{'a','e','i','o','u'}){
//             total = (total+count(n-1,c))% MOD;
//         }
//         return (int) total;        
//     }
//     private int idx(char c) {
//         if (c == 'a') return 0;
//         if (c == 'e') return 1;
//         if (c == 'i') return 2;
//         if (c == 'o') return 3;
//         return 4; // 'u'
//     }

//     private long count(int remaining,char last){
//         if(remaining == 0) return 1;
//         int i = idx(last);
//         if (memo[remaining][i] != -1) return memo[remaining][i]; 

//         long ways =0;

//         if(last == 'a'){
//             ways = count(remaining-1,'e');
//         }
//         else if ( last == 'e'){
//             ways = count(remaining-1,'a')+ count(remaining-1,'i');
//         }
//         else if (last == 'i') {
//             ways = count(remaining - 1, 'a') 
//                  + count(remaining - 1, 'e')
//                  + count(remaining - 1, 'o') 
//                  + count(remaining - 1, 'u');
//         }else if (last == 'o') {
//             ways = count(remaining - 1, 'i') 
//                  + count(remaining - 1, 'u');
//         }else { 
//             ways = count(remaining - 1, 'a');
//         }
//         return memo[remaining][i] = ways % MOD;
//     }
// }

// Top Down approach 
// class Solution {
//     private static final int MOD = 1_000_000_007;

//     public int countVowelPermutation(int n) {
//         long[][] dp = new long[n][5];
//         for (int v = 0; v < 5; v++) dp[0][v] = 1;

//         for (int r = 1; r < n; r++) {
//             dp[r][0] = dp[r-1][1] % MOD;                                    
//             dp[r][1] = (dp[r-1][0] + dp[r-1][2]) % MOD;                     
//             dp[r][2] = (dp[r-1][0] + dp[r-1][1] + dp[r-1][3] + dp[r-1][4]) % MOD;
//             dp[r][3] = (dp[r-1][2] + dp[r-1][4]) % MOD;                     
//             dp[r][4] = dp[r-1][0] % MOD;                                    
//         }

//         long total = 0;
//         for (int v = 0; v < 5; v++) {
//             total = (total + dp[n-1][v]) % MOD;
//         }
//         return (int) total;
//     }
// }