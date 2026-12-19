import java.util.*;
class Solution {
    public int[] solution(String s) {
        int[] answer = {0,0};
        while(!s.equals("1")){
            int number = 0;
            for(int i=0; i<s.length(); i++){
                if(s.charAt(i) == '0') number++; // 0의 개수
            }
            answer[1]+=number;
            answer[0]++;
            int one = s.length() - number;
            StringBuilder sb = new StringBuilder();
            while(one>0){
                sb.append(one%2);
               one/=2;
            }
            s = sb.reverse().toString();
        }
        
        // 비효율적인 방식으로 짠거라 새로 로직을 구성한다.
        // do{
        //     for(int i=0; i<sb.length(); i++){
        //         if(sb.charAt(i)=='0') {
        //             sb.deleteCharAt(i);
        //             answer[1]++;
        //             i--;
        //         }
        //     }
        //     int len = sb.length();
        //     sb = new StringBuilder();
        //     while(len>0){
        //         sb.append(len%2);
        //         len/=2;
        //     }
        //     sb.reverse();
        //     answer[0]++;
        // }while(!sb.toString().equals("1")); 
        
        return answer;
    }
}
