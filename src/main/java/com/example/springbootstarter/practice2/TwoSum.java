package com.example.springbootstarter.practice2;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    public static void main (String[] args) {
        System.out.println(Arrays.toString(twoSum(new Integer[]{8, 11, 7, 2}, 89)));
    }

    private static Integer[] twoSum(Integer[] nums, Integer target) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < nums.length; i ++) {
            Integer num = nums[i];
            map.put(num, i);
            Integer pair = target - num;
            if(map.containsKey(pair)) {
                return new Integer[]{map.get(pair),map.get(num)};
            }
        }
        return null;
    }
}
