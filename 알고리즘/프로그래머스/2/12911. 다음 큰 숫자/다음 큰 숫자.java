import java.util.*;
class Solution {
    public int solution(int n) {
        int answer = 0;
        StringBuilder sb1 = new StringBuilder(); // n의 2진수 
        int s1 = 0; // 1의 갯수
        int num = n ;
        while(num>0){
            if(num%2==1) s1++;
            num/=2;
        }
        
        while(true){
            sb1 = new StringBuilder();
            int s2 = 0;
            n++;
            num = n;
            while(num>0){
                if(num%2==1) s2++;
                num/=2;
            }
            if(s1==s2) break;
        }

        // System.out.print(s1);

        return n;
    }
}