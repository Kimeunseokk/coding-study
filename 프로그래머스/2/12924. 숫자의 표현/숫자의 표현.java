class Solution {
    public int solution(int n) {
        int answer = 0;
        for(int i=1; i<=n; i++){
            int number = 0;
            for(int j=i; j<=n; j++){
                number+=j;
                if(number == n) answer++;
                else if(number>n) break;
            }
           // for(int j=i; j>0; j--){
           //     number+=j;
           //     if(number==n) {
           //         answer++;
           //     }
           //     if(number>n) break; // 불필요한 연산은 하지 않게 설정한다
           //  }
        }
        return answer;
    }
}