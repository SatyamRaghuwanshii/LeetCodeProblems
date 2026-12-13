class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < s.length(); i+=2){
            char ch = s.charAt(i);
            if(i+1 >= s.length()){
                sb.append(ch);
                break;
            }
            int digit = s.charAt(i+1) - '0';
            char nextChar = shift(ch,digit);
            sb.append(ch).append(nextChar);
        }
        return sb.toString();
    }
    private char shift(char ch, int d){
        int nextChar = (int) ch + d;
        return (char) nextChar;
    }
}