import java.util.*;

class Solution {
    public int solution(int[] nums) {
        Set<Integer> set = new HashSet<>();
        int n = nums.length / 2 ;
        for(int value : nums){
            set.add(value);
        } // set은 중복을 자동으로 걸러줌
        
        
        return Math.min(set.size(),n);
    }
}