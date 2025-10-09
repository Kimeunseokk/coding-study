import java.util.*;
class Solution {
    public int[] solution(int[] array, int[][] commands) {
        int[] answer = new int[commands.length];
        for(int i=0; i<commands.length; i++){
            int start = commands[i][0]; // 시작점
            int end = commands[i][1]; // 끝점
            int num = commands[i][2];  // 위치
            
            int number[] = Arrays.copyOfRange(array,start-1,end);
            Arrays.sort(number);
            answer[i] = number[num-1];
            
        }
        return answer;
    }
}