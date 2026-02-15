import javax.swing.*;
import java.util.*;

public class Blind75 {
    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int need = target - nums[i];
            if (map.containsKey(need)) {
                return new int[]{map.get(need), i};
            }
            map.put(nums[i], i);
        }
        return new int[]{-1, -1};
    }

    public static boolean containsDuplicate(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            if (set.contains(nums[i])) {
                return true;
            }
            set.add(nums[i]);
        }
        return false;
    }

    public static int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;
        for (int i = 0; i < prices.length; i++) {
            minPrice = Math.min(minPrice, prices[i]);
            maxProfit = Math.max(maxProfit, prices[i] - minPrice);
        }
        return maxProfit;
    }

    public static boolean validAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            map.put(c, map.getOrDefault(c, 0) + 1);
            map.put(t.charAt(i), map.getOrDefault(t.charAt(i), 0) - 1);
        }
        for (char c : map.keySet()) {
            if (map.get(c) != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean isValidParentheses(String s) {
        Stack<Character> st = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(' || c == '[' || c == '{') {
                st.push(c);
            } else {
                if (st.empty()) return false;
                char top = st.pop();
                if ((c == ')' && top != '(') || (c == ']' && top != '[') || (c == '}' && top != '{')) {
                    return false;
                }
            }
        }
        return st.isEmpty();
    }

    public static int[] maxSubArray(int[] nums) {
        int maxSum = Integer.MIN_VALUE;
        int sum = 0;
        int start = 0, ansStart = 0, ansEnd = 0;
        for (int i = 0; i < nums.length; i++) {
            if (sum == 0) {
                start = i;
            }
            sum += nums[i];
            if (sum > maxSum) {
                maxSum = sum;
                ansStart = start;
                ansEnd = i;
            }
            if (sum < 0) {
                sum = 0;
            }
        }
        return new int[]{maxSum, ansStart, ansEnd};
    }

    public static int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];
        int prefix = 1;
        for (int i = 0; i < nums.length; i++) {
            result[i] = prefix;
            prefix *= nums[i];
        }
        int suffix = 1;
        for (int i = n - 1; i >= 0; i--) {
            result[i] *= suffix;
            suffix *= nums[i];
        }
        return result;
    }

    public static int maxProductSubArray(int[] nums) {
        int maxProduct = nums[0];
        int minProduct = nums[0];
        int ans = nums[0];
        for (int i = 1; i < nums.length; i++) {
            int tempMax = Math.max(nums[i], Math.max(maxProduct * nums[i], minProduct * nums[i]));
            int tempMin = Math.min(nums[i], Math.min(maxProduct * nums[i], minProduct * nums[i]));
            maxProduct = tempMax;
            minProduct = tempMin;
            ans = Math.max(ans, maxProduct);
        }
        return ans;
    }

    public static int findMin(int[] nums) {
        int low = 0, high = nums.length - 1;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] > nums[high]) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        return nums[low];
    }

    public static int searchRotatedSortedArray(int[] nums, int target) {
        int low = 0, high = nums.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] == target) return mid;
            if (nums[low] <= nums[mid]) {
                if (nums[low] <= target && target < nums[mid]) {
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            } else {
                if (nums[mid] < target && target <= nums[high]) {
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            }
        }
        return -1;
    }

    public static List<List<Integer>> threeSum(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) continue;
            int left = i + 1, right = n - 1;
            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];
                if (sum == 0) {
                    ans.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    left++;
                    right--;
                    while (left < right && nums[left] == nums[left - 1]) left++;
                    while (left < right && nums[right] == nums[right + 1]) right--;
                } else if (sum > 0) {
                    right--;
                } else {
                    left++;
                }
            }
        }
        return ans;
    }

    public int[][] insertInterval(int[][] intervals, int[] newInterval) {
        int n = intervals.length, i = 0;
        List<int[]> res = new ArrayList<>();
        while (i < n && intervals[i][1] < newInterval[0]) {
            res.add(intervals[i]);
            i++;
        }
        while (i < n && newInterval[1] >= intervals[i][0]) {
            newInterval[0] = Math.min(newInterval[0], intervals[i][0]);
            newInterval[1] = Math.max(newInterval[1], intervals[i][1]);
            i++;
        }
        res.add(newInterval);
        while (i < n) {
            res.add(intervals[i]);
            i++;
        }
        return res.toArray(new int[res.size()][]);
    }

    public static int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        List<List<Integer>> res = new ArrayList<>();
        for (int i = 0; i < intervals.length; i++) {
            if (res.isEmpty() || res.get(res.size() - 1).get(1) < intervals[i][0]) {
                res.add(Arrays.asList(intervals[i][0], intervals[i][1]));
            } else {
                int maxEnd = Math.max(res.get(res.size() - 1).get(1), intervals[i][1]);
                res.get(res.size() - 1).set(1, maxEnd);
            }
        }
        return res.stream().map(l -> l.stream().mapToInt(Integer::intValue).toArray()).toArray(int[][]::new);
    }

    public static int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));
        int count = 0;
        int prevEnd = Integer.MIN_VALUE;
        for (int i = 0; i < intervals.length; i++) {
            if (intervals[i][0] >= prevEnd) {
                prevEnd = intervals[i][1];
            } else {
                count++;
            }
        }
        return count;
    }
public static int[][] findMissingAndRepetition(int[] nums) {
    int n = nums.length;
    int xor = 0;

    // XOR all array elements and numbers from 1 to n
    for (int i = 0; i < n; i++) {
        xor ^= nums[i];
        xor ^= (i + 1);
    }

    // Get rightmost set bit
    int number = xor & -xor;

    int zero = 0, one = 0;

    // Divide elements into two groups and XOR separately
    for (int i = 0; i < n; i++) {
        if ((nums[i] & number) == 0) {
            zero ^= nums[i];
        } else {
            one ^= nums[i];
        }

        if (((i + 1) & number) == 0) {
            zero ^= (i + 1);
        } else {
            one ^= (i + 1);
        }
    }

    // Determine which is missing and which is repeated
    int count = 0;
    for (int num : nums) {
        if (num == zero) {
            count++;
        }
    }
    if (count == 2)
        return new int[][]{{zero}, {one}};
    else
        return new int[][]{{one}, {zero}};
    }

    public static boolean canAttendMeetings(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));


        for (int i = 1; i < intervals.length; i++) {
            if(intervals[i-1][1] >intervals[i][0]){
                return false;
            }
        }

        return true;
    }


    public static int minMeetingRooms(int[][] intervals){
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));


        PriorityQueue<Integer> minHeap = new PriorityQueue<>(); // stores end times

        for (int[] it : intervals) {
            // If the earliest ending meeting ends on/before current start, reuse its room
            if (!minHeap.isEmpty() && minHeap.peek() <= it[0]) {
                minHeap.poll();
            }
            // Allocate room for current meeting (new or reused)
            minHeap.offer(it[1]);
        }
        // Heap size is the number of rooms needed at the peak
        return minHeap.size();

    }

    public static int longestNonRepeatingSubstring(String s){
        int n=s.length();
        int HashLen = 256;
        int[] hash = new int[HashLen];
        Arrays.fill(hash, -1);

        int l = 0, r = 0, maxLen = 0;
        while (r < n) {
            /* If current character s.charAt(r)
               is already in the substring */
            if (hash[s.charAt(r)] >= l) {
                /* Move left pointer to the right
                   of the last occurrence of s.charAt(r) */
                l = Math.max(hash[s.charAt(r)] + 1, l);
            }

            // Calculate the current substring length
            int len = r - l + 1;

            // Update maximum length found so far
            maxLen = Math.max(len, maxLen);

            /* Store the index of the current
               character in the hash table */
            hash[s.charAt(r)] = r;

            // Move right pointer to next position
            r++;
        }

        // Return the maximum length found
        return maxLen;
    }


    public static boolean isPalindrome(int n){
      int reverseNumber=0;
      int duplicate=n;


      while(n>0){
            int lastDigit=n%10;
            reverseNumber=reverseNumber*10+lastDigit;
            n/=10;
      }

      return reverseNumber==duplicate;
    }

    public static int climbStairs(int n){
        if(n<=2) return n;
        int[] dp = new int[n+1];
        dp[1]=1;
        dp[2]=2;

        for(int i=3;i<=n;i++){
            dp[i]=dp[i-1]+dp[i-2];
        }
        return dp[n];
    }

    public static void main(String[] args) {
      /*
        // 1. Two Sum
        int[] resultTwoSum = Blind75.twoSum(new int[]{2, 7, 11, 15}, 9);
        Arrays.stream(resultTwoSum).forEach(System.out::println); // Output: [0, 1]

        // 2. Contains duplicate
        System.out.println(Blind75.containsDuplicate(new int[]{1, 2, 3})); // Output: false
        System.out.println(Blind75.containsDuplicate(new int[]{1, 2, 2})); // Output: true

        // 3. Best Time to Buy and Sell Stock
        System.out.println(Blind75.maxProfit(new int[]{7, 1, 5, 3, 6, 4})); // Output: 5

        // 4. Valid Anagram
        System.out.println(Blind75.validAnagram("anagram", "nagaram")); // Output: true
        System.out.println(Blind75.validAnagram("rat", "car")); // Output: false

        // 5. Valid Parentheses
        System.out.println(Blind75.isValidParentheses("()[]{}")); // Output: true

        // 6. MaxSum subarray
        int[] resultMaxSubArray = Blind75.maxSubArray(new int[]{-2,1,-3,4,-1,2,1,-5,4});
        System.out.println(Arrays.toString(resultMaxSubArray)); // Output: [6, 3, 6]

        // 7. Product of Array Except Self
        int[] resultProductExceptSelf = Blind75.productExceptSelf(new int[]{1, 2, 3, 4});
        System.out.println(Arrays.toString(resultProductExceptSelf)); // Output: [24, 12, 8, 6]

        // 8. Maximum Product Subarray
        System.out.println(Blind75.maxProductSubArray(new int[]{2, 3, -2, 4})); // Output: 6

        // 9. Minimum in Rotated Sorted Array
        System.out.println(Blind75.findMin(new int[]{3, 4, 5, 1, 2})); // Output: 1

        // 10. Search in Rotated Sorted Array
        System.out.println(Blind75.searchRotatedSortedArray(new int[]{4, 5, 6, 7, 0, 1, 2}, 0)); // Output: 4

        // 11. 3 Sum problem
        List<List<Integer>> resultThreeSum = Blind75.threeSum(new int[]{-1, 0, 1, 2, -1, -4});
        resultThreeSum.forEach(list -> System.out.println(list)); // Output: [[-1, -1, 2], [-1, 0, 1]]

        // 12. Insert interval
        int[][] resultInsertInterval = new Blind75().insertInterval(new int[][]{{1, 3}, {6, 9}}, new int[]{2, 5});
        Arrays.stream(resultInsertInterval).forEach(interval -> System.out.println(Arrays.toString(interval))); // Output: [[1, 5], [6, 9]]

        // 13. Merge Intervals
        int[][] resultMergeIntervals = Blind75.merge(new int[][]{{1, 3}, {2, 6}, {8, 10}, {15, 18}});
        Arrays.stream(resultMergeIntervals).forEach(interval -> System.out.println(Arrays.toString(interval))); // Output: [[1, 6], [8, 10], [15, 18]]

        // 14. Non Overlapping Intervals
        int resultNonOverlappingIntervals = Blind75.eraseOverlapIntervals(new int[][]{{1, 2}, {2, 3}, {3, 4}, {1, 3}});
        System.out.println(resultNonOverlappingIntervals); // Output: 1*/

        // 15. Missing and repetition number
        //int[][] resultMissingAndRepetition = Blind75.findMissingAndRepetition(new int[]{1, 2, 2, 4});
        //Arrays.stream(resultMissingAndRepetition).map(x-> Arrays.toString(x)).forEach((x)->{System.out.println(x);}); // Output: [2, 3]

        // 16. Meeting rooms
       // int[][] intervals = {{0, 30}, {5, 10}, {15, 20}};
        //System.out.println(Blind75.canAttendMeetings(intervals)); // Output: false

        //17. Meeting rooms 2
        // int[][] intervals2 = {{0, 30}, {5, 10}, {15, 20}};
        //System.out.println(Blind75.minMeetingRooms(intervals2)); // Output: 2*/

        //18 Longest Substring Without Repeating Characters
        //System.out.println(Blind75.longestNonRepeatingSubstring("abcabcbb")); // Output: 3

     /*   //19 Palindrome Number
        System.out.println(Blind75.isPalindrome(121)); // Output: true
        System.out.println(Blind75.isPalindrome(-121)); // Output: false*/




        //DYNAMIC PROGRAMMING PROBLEMS
        //20. Climbing Stairs
         // System.out.println(Blind75.climbStairs(5)); // Output:8
    }

}