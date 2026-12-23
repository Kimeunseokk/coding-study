    import java.util.*;
    class Solution {
        public int solution(int[] people, int limit) {
            int answer = 0; // 모든 사람들을 구출하는 보트의 수
            Arrays.sort(people);
            int left = 0;
            int right = people.length-1;
            while(left<=right){
                if(people[left] + people[right] <= limit)   // 값이 필요할 때는 인덱스로 꺼냄
                    left++; 
                right--;
                answer++;
            }
            return answer;
        }
    }