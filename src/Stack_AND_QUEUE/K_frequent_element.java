// K frequent Element

// class Solution {
//     public int[] topKFrequent(int[] nums, int k) {
//         HashMap<Integer,Integer> map = new HashMap<>();

//         for(int num: nums){
//             map.put(num,map.getOrDefault(num,0)+1);
//         }
//         PriorityQueue<Integer> pq  = new PriorityQueue<>(
//             (a,b) -> map.get(a) - map.get(b)
//         );
//         for(int num : map.keySet()) {
//             pq.add(num);

//             if(pq.size() > k) {
//                 pq.poll();
//             }
//         }

//         int[] ans = new int[k];

//         for(int i = 0; i < k; i++) {
//             ans[i] = pq.poll();
//         }
//         return ans;
//     }
// }


// HashMap and list


// import java.util.*;

// class Solution {
//     public int[] topKFrequent(int[] nums, int k) {

//         HashMap<Integer, Integer> map = new HashMap<>();

//         for(int num : nums) {
//             map.put(num, map.getOrDefault(num, 0) + 1);
//         }

//         List<Integer> list = new ArrayList<>(map.keySet());

//         list.sort((a, b) -> map.get(b) - map.get(a));

//         int[] ans = new int[k];

//         for(int i = 0; i < k; i++) {
//             ans[i] = list.get(i);
//         }

//         return ans;
//     }
// }
