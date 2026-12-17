import java.util.*;
class Solution {
    public String solution(String s) {
        String answer  = "";
        String[] ans = s.split(" ");
        int[] num = new int[ans.length];
        for(int i=0; i<ans.length; i++){
            num[i] = Integer.parseInt(ans[i]);
        }
        Arrays.sort(num);
    
        int max = num[num.length-1];
        int min = num[0];
        
        return String.valueOf(min)+" "+String.valueOf(max);
    }
}