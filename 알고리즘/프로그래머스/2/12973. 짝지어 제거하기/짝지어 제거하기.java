import java.util.*;

class Solution
{
    public int solution(String s)
    {
        int answer = 0;
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<s.length(); i++){
            char c = s.charAt(i);
            int last = sb.length()-1;
            if(last>=0 && sb.charAt(last)==c) sb.deleteCharAt(last);
            else sb.append(c);
        }
        if(sb.length() == 0) answer = 1;
        // String sen = sb.toString();
        // System.out.print(sen);
       
        return answer;
    }
}