import java.util.*;
class Solution {
    public int[] solution(int[] progresses, int[] speeds) {
        Queue<Integer> q = new LinkedList<>();
        // 스택사용시 우선순위를 지킬 수 없기 때문에 선입선출인 큐를 사용해야한다.
        // 남은 일수를 q에 넣는다.
        LinkedList <Integer> answer = new LinkedList<>();
        for(int i=0; i<progresses.length; i++){
            int day = ((100-progresses[i])/speeds[i]);
            if((100-progresses[i])%speeds[i] != 0) day++;
            q.add(day);
        } 
        int first = q.poll();
        int count = 1;
        while(!q.isEmpty()){ // 모든 q값을 poll할때까지
            if(first>=q.peek()){
                q.poll();
                count++;
            }
            else{
                answer.add(count);
                first = q.poll();
                count = 1;
            }
        }
        answer.add(count);
       
        return answer.stream().mapToInt(Integer::intValue).toArray();
    }
}