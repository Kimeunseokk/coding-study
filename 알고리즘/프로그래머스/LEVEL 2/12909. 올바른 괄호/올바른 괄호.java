import java.util.*;
class Solution {
    boolean solution(String s) {
        boolean answer = true;
        Queue<Character> q = new LinkedList<>();
        for(int i=0; i<s.length(); i++){
            char c = s.charAt(i);
            if(c=='(') q.add(c);
            else{
                if(q.isEmpty()) return false;
                q.poll();
            }
        }
        return q.isEmpty();
    }
}