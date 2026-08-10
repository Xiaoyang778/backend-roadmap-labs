package com.xiaoyang.roadmap.week0203.leetcode;

import java.util.HashMap;

class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] res = new int[2];
        HashMap<Integer,Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i],i);
        }
        for (int i = 0; i < nums.length; i++) {
            int temp = target - nums[i];
            map.remove(nums[i]);
            if (map.containsKey(temp)){ //如果检测成功了 也就是相加为num了
                res[0] = i;
                res[1] = map.get(temp);
                return  res;
            }
            map.put(nums[i],i);
        }
        return res;
    }
}