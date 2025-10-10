import java.util.*;

class Solution {
    public int solution(int[][] sizes) {
        int i = 0;
        int[] row = new int[sizes.length]; // 행(가로)
        int[] column = new int[sizes.length]; // 열(세로)
        int w = 0;
        int h = 0; // w, h는 반복문밖에 선언해도 상관없지만 가독성을 위해 안쪽에 쓰는 것이 좋다
        for(int[] num : sizes){
                // 회전 고려: 가로가 항상 더 길게 맞춤
            row[i] = Math.max(num[0], num[1]);
            column[i] = Math.min(num[0], num[1]);

            if(w<row[i]) w = row[i];
            if(h<column[i]) h = column[i];
            i++;
        }
        return w*h;
    }
}