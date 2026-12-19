import java.util.*;

class Solution {
    public int solution(String[][] clothes) {
        Map<String,Integer> map = new HashMap<>();
        for(String[] kind : clothes){
            String type = kind[1];
            map.put(type, map.getOrDefault(type,0)+1);
        }
        int answer = 1;
        for(int count : map.values()){
            answer *= (count+1);
        }
        return answer-1; //아무것도 안입는 경우는 제외한다
    }
}