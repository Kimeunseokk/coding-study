import java.util.*;
class Solution {
    public int[] solution(int[] array, int[][] commands) {
        int[] answer = new int[commands.length];
        int i = 0;
        for(int []command : commands){
            int start = command[0];
            int end = command[1];
            int num = command[2];
            
            int[] number = Arrays.copyOfRange(array,start-1,end);
            Arrays.sort(number);
            answer[i++] = number[num-1];
        }
        return answer;
    }
}