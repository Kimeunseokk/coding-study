class Solution {
    public int[] solution(int brown, int yellow) {
        int[] answer = new int[2];
        for(int i=1; i<brown-1; i++){
            for(int j=1; j<brown-1; j++){
                if(i*j == brown+yellow&&(i-2)*(j-2)==yellow) {
                    answer[0] = i; answer[1] = j;
                }
            }
        }
        return answer;
    }
}