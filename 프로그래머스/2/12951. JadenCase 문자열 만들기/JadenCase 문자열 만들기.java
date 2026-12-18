class Solution {
    public String solution(String s) {
        String answer = "";
        String[] sen = s.split(" ",-1);
        for(int i=0; i<sen.length; i++){
            if(sen[i].length()>0){
                char c  = Character.toUpperCase(sen[i].charAt(0));
                answer+= c + sen[i].substring(1).toLowerCase();
            }
            if(i<sen.length-1)answer+=" ";
        }
        return answer;
    }
}