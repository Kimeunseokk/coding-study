// 수확한 귤 중 k개를 골라 상자에 담아서 판매.
import java.util.*;
class Solution {
    public int solution(int k, int[] tangerine) {
        int answer = 0;
        int[] bag = new int[k];
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<tangerine.length; i++){
            map.put(tangerine[i],map.getOrDefault(tangerine[i],0)+1);
        }
        List<Integer> count = new ArrayList<>(map.values());
        Collections.sort(count, Collections.reverseOrder());
        int sum =0 ;
        for(int i=0; i<count.size(); i++){
            sum += count.get(i);
            answer++;
            if(sum>=k) break;
        }
        return answer;
    }
}