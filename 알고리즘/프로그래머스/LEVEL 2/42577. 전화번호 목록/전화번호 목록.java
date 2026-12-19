import java.util.Arrays;

class Solution {
    public boolean solution(String[] phone_book) {
        // 배열 정렬
        Arrays.sort(phone_book);

        // 인접한 두 번호만 비교하면 됨
        for(int i = 0; i < phone_book.length - 1; i++) {
            if(phone_book[i+1].indexOf(phone_book[i])==0) {
                return false;
            }
        }

        return true;
    }
}