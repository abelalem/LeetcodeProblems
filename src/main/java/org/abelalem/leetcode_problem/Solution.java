/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package org.abelalem.leetcode_problem;

import java.util.*;

/**
 *
 * @author alemayehu
 */
public class Solution {
    static class LinkedList {
        public int value;
        public LinkedList next;
        public LinkedList prev;

        public LinkedList(int value) {
            this.value = value;
            this.next = null;
            this.prev = null;
        }
    }
    // 128. Longest Consecutive Sequence
    public int longestConsecutive(int[] nums) {
        Set<Integer> numSet = new HashSet<>();
        int longest;
        int tmpLongest;

        if (nums.length == 0) {
            return 0;
        }

        for (int num : nums) {
            numSet.add(num);
        }

        longest = 0;
        for (int num : numSet) {
            tmpLongest = 1;
            if (numSet.contains(num - 1)) {
                continue;
            }

            while (numSet.contains(num + 1)) {
                tmpLongest++;
                num++;
            }

            longest = Math.max(tmpLongest, longest);
        }

        return longest;
    }

    // 125. Valid Palindrome
    public boolean isPalindrome(String s) {
        char[] strChars = s.toLowerCase().toCharArray();
        StringBuilder strBuilder = new StringBuilder();
        int middle;

        for (char strChar : strChars) {
            if (strChar >= 'a' && strChar <= 'z') {
                strBuilder.append(strChar);
            } else if (strChar >= '0' && strChar <= '9') {
                strBuilder.append(strChar);
            }
        }

        strChars = strBuilder.toString().toCharArray();

        middle = strChars.length / 2;

        for (int i = 0; i < middle; i++) {
            int charIndex = (strChars.length - 1) - i;
            if (strChars[i] != strChars[charIndex]) {
                return false;
            }
        }

        return true;
    }

    // 167. Two Sum II - Input Array is Sorted
    public int[] twoSum(int[] numbers, int target) {
        int[] twoSumIndexes = new int[2];
        Map<Integer, Integer> twoSumMap = new HashMap<>();
        int diff;

        for (int i = 0; i < numbers.length; i++) {
            diff = target - numbers[i];

            if (twoSumMap.containsKey(diff)) {
                return new int[]{twoSumMap.get(diff) + 1, i + 1};
            } else if (twoSumMap.containsKey(numbers[i])) {
                continue;
            }

            twoSumMap.put(numbers[i], i);
        }

        return twoSumIndexes;
    }

    // 15. 3Sum
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> triplets = new ArrayList<>();
        int sum;
        int left, right;
        int[] sortedNums = sortNums(nums);

        for (int i = 0; i < sortedNums.length; i++) {
            if (i > 0 && sortedNums[i] == sortedNums[i - 1]) {
                continue;
            }

            left = i + 1;
            right = sortedNums.length - 1;

            while (left < right) {
                sum = sortedNums[i] + sortedNums[left] + sortedNums[right];
                if (sum > 0) {
                    right--;
                } else if (sum < 0) {
                    left++;
                } else {
                    triplets.add(List.of(sortedNums[i], sortedNums[left], sortedNums[right]));
                    left++;
                    while (nums[left] == sortedNums[left - 1] && left < right) {
                        left++;
                    }
                }
            }
        }

        return triplets;
    }

    private int[] sortNums(int[] nums) {
        int left = 0;
        int right = nums.length - 1;
        int min = nums[left];
        int minIndex = left;
        int max = nums[right];
        int maxIndex = right;
        int tmpNum;

        while (left < right) {
            // Find min
            for (int i = left; i <= right; i++) {
                if (nums[i] < min) {
                    min = nums[i];
                    minIndex = i;
                }
            }
            tmpNum = nums[left];
            nums[left] = nums[minIndex];
            nums[minIndex] = tmpNum;

            // Find max
            for (int i = left; i <= right; i++) {
                if (nums[i] > max) {
                    max = nums[i];
                    maxIndex = i;
                }
            }
            tmpNum = nums[right];
            nums[right] = nums[maxIndex];
            nums[maxIndex] = tmpNum;
            left++;
            right--;
            min = nums[left];
            minIndex = left;
            max = nums[right];
            maxIndex = right;
        }

        return nums;
    }

    // 11. Container With Most Water
    public int maxArea(int[] height) {
        int area = 0;
        int tmpArea;
        int left = 0;
        int right = height.length - 1;

        while (left < right) {
            if (height[left] < height[right]) {
                tmpArea = (right - left) * height[left];
                left++;
            } else {
                tmpArea = (right - left) * height[right];
                right--;
            }

            area = Math.max(area, tmpArea);
        }

        return area;
    }

    // 42. Trapping Rain Water
    public int trap(int[] height) {
        int trappedWater = 0;
        int[] maxLeft = new int[height.length];
        int[] maxRight = new int[height.length];
        int[] minHeight = new int[height.length];

        maxLeft[0] = 0;
        for (int i = 1; i < height.length; i++) {
            maxLeft[i] = Math.max(maxLeft[i - 1], height[i - 1]);
        }

        maxRight[height.length - 1] = 0;
        for (int i = height.length - 2; i >= 0; i--) {
            maxRight[i] = Math.max(maxRight[i + 1], height[i + 1]);
        }

        for (int i = 0; i < height.length; i++) {
            minHeight[i] = Math.min(maxLeft[i], maxRight[i]);
        }

        for (int i = 0; i < height.length; i++) {
            if (minHeight[i] > height[i]) {
                trappedWater += (minHeight[i] - height[i]);
            }
        }

        return trappedWater;
    }

    // 121. Best Time to Buy and Sell Stock
    public int maxProfit(int[] prices) {
        if (prices.length < 2) {
            return 0;
        }

        int profit;
        int maxProfit = 0;
        int minIndex = 0;
        int maxIndex = 1;

        while (maxIndex < prices.length) {
            if (prices[minIndex] < prices[maxIndex]) {
                profit = prices[maxIndex] - prices[minIndex];
                if (profit > maxProfit) {
                    maxProfit = profit;
                }
            } else {
                minIndex = maxIndex;
            }

            maxIndex++;
        }

        return maxProfit;
    }

    // 3. Longest Substring Without Repeating Characters
    public int lengthOfLongestSubstring(String s) {
        char[] chars = s.toCharArray();
        int start = 0;
        int longest = 0;
        Map<Character, Integer> charMap = new HashMap<>();

        for(int i = 0; i < chars.length; i++) {
            if(charMap.containsKey(chars[i])) {
                if(start <= charMap.get(chars[i])) {
                    start = charMap.get(chars[i]) + 1;
                }
                charMap.replace(chars[i], i);
            }
            else {
                charMap.put(chars[i], i);
            }

            longest = Math.max(longest, (i - start) + 1);
        }

        return longest;
    }

    // 424. Longest Repeating Character Replacement
    public int characterReplacement(String s, int k) {
        int longest = 0;
        int start = 0;
        char[] chars = s.toCharArray();
        int[] charCount = new int[26];
        int maxCharCount = 0;

        for(int i = 0; i < chars.length; i++) {
            charCount[chars[i] - 'A']++;
            maxCharCount = Math.max(maxCharCount, charCount[chars[i] - 'A']);
            if(1  + (i - start) - maxCharCount <= k) {
                longest = Math.max(longest, 1 + (i - start));
            }
            else {
                charCount[chars[start] - 'A']--;
                start++;
                maxCharCount--;
            }
        }

        return longest;
    }

    // 567. Permutation in String
    public boolean checkInclusion(String s1, String s2) {
        int maxWindowSize = s1.length();
        int windowSize = 0;
        char[] s1Chars = s1.toLowerCase().toCharArray();
        char[] s2Chars = s2.toLowerCase().toCharArray();
        int[] s1CharCount = new int[26];
        int[] s2CharCount = new int[26];

        for(char c : s1Chars) {
            s1CharCount[c - 'a']++;
        }

        char c;
        for(int i = 0; i < s2Chars.length; i++) {
            if(i >= maxWindowSize) {
                c = s2Chars[i - maxWindowSize];

                s2CharCount[c - 'a']--;

                if(s2CharCount[c - 'a'] < s1CharCount[c - 'a']) {
                    windowSize--;
                }
            }

            c = s2Chars[i];
            s2CharCount[c - 'a']++;

            if(s1CharCount[c - 'a'] > 0 && s2CharCount[c - 'a'] <= s1CharCount[c - 'a']) {
                windowSize++;
            }

            if(windowSize == maxWindowSize) {
                return true;
            }
        }

        return false;
    }

    // 1929. Concatenation of Array
    public int[] getConcatenation(int[] nums) {
        int[] result = new int[2 * nums.length];

        for(int i = 0; i < nums.length; i++) {
            result[i] = nums[i];
            result[i + nums.length] = nums[i];
        }

        return result;
    }

    // 14. Longest Common Prefix
    public String longestCommonPrefix(String[] strs) {
        if(strs.length == 0) {
            return "";
        }

        String commonPrefix = strs[0];

        int length = commonPrefix.length();
        for(int i = 1; i < strs.length; i++) {
            length = Math.min(length, strs[i].length());
            if(length < commonPrefix.length()) {
                commonPrefix = commonPrefix.substring(0, length);
            }
            for(int j = 0; j < length; j++) {
                if(commonPrefix.charAt(j) != strs[i].charAt(j)) {
                    if(j == 0) {
                        return "";
                    }
                    else if (j <= commonPrefix.length() - 1) {
                        commonPrefix = commonPrefix.substring(0, j);
                        length = j;
                        break;
                    }
                }
            }
        }

        return commonPrefix;
    }

    // 27. Remove Element
    public int removeElement(int[] nums, int val) {
        int index = 0;

        for(int num : nums) {
            if(num == val) {
                continue;
            }

            nums[index] = num;
            index++;
        }

        return index;
    }

    // 169. Majority Element
    public int majorityElement(int[] nums) {

        int element;
        int count;

        if(nums.length == 0) {
            return 0;
        }

        /* Using HashMap
        element = 0;
        count = 0;
        Map<Integer, Integer> elementCount = new HashMap<>();
        for(int num : nums) {
            if(elementCount.containsKey(num)) {
                elementCount.replace(num, elementCount.get(num) + 1);
            }
            else {
                elementCount.put(num, 1);
            }

            if(elementCount.get(num) > count) {
                element = num;
                count = elementCount.get(num);
            }
        }
        // */

        /* O(1) memory */
        element = nums[0];
        count = 1;
        for(int i = 1; i < nums.length; i++) {
            if(element == nums[i]) {
                count++;
            }
            else if(count > 0) {
                count--;
            }
            else {
                element = nums[i];
                count = 1;
            }
        }

        return element;

    }

    // 912. Sort an Array
    public int[] sortArray(int[] nums) {
        int[] posNums;
        int[] negNums;
        int posCount = 0, posIndex = 0;
        int negCount = 0, negIndex = 0;
        int numIndex = 0;

        for(int num : nums) {
            if(num >= 0) {
                posCount++;
            }
            else {
                negCount++;
            }
        }

        posNums = new int[posCount];
        negNums = new int[negCount];

        for(int num : nums) {
            if(num >= 0) {
                posNums[posIndex++] = num;
            }
            else {
                negNums[negIndex++] = Math.abs(num);
            }
        }

        if(posNums.length > 0) {
            posSortArray(posNums);
        }

        if(negNums.length > 0){
            posSortArray(negNums);
        }

        for(int i = negNums.length - 1; i >= 0; i--) {
            nums[numIndex++] = -1 * negNums[i];
        }

        for(int num : posNums) {
            nums[numIndex++] = num;
        }

        return nums;
    }

    private void posSortArray(int[] nums) {
        int index;
        LinkedList[] sortedNums = new LinkedList[nums.length];
        LinkedList node;
        int max = Math.abs(nums[0]);

        for(int i = 1; i < nums.length; i++) {
            if(Math.abs(nums[i]) > max) {
                max = Math.abs(nums[i]);
            }
        }

        for(int num : nums) {
            index = (int)((nums.length * (long)num)/(1 + max));
            index = Math.abs(index);
            node = new LinkedList(num);

            if(sortedNums[index] == null) {
                sortedNums[index] = node;
            }
            else {
                LinkedList prevListNode = sortedNums[index].prev;
                LinkedList listNode = sortedNums[index];

                do {
                    if(num <= listNode.value) {
                        if(prevListNode == null) {
                            sortedNums[index] = node;
                        }
                        else {
                            prevListNode.next = node;
                        }

                        node.prev = prevListNode;
                        node.next = listNode;
                        listNode.prev = node;

                        break;
                    }

                    prevListNode = listNode;
                    listNode = listNode.next;
                } while(listNode != null);

                if(listNode == null) {
                    prevListNode.next = node;
                    node.prev = prevListNode;
                }
            }
        }

        index = 0;
        for(LinkedList listNode : sortedNums) {
            if(listNode == null) {
                continue;
            }

            do {
                nums[index++] = listNode.value;

                listNode = listNode.next;
            } while(listNode != null);
        }
    }
}
