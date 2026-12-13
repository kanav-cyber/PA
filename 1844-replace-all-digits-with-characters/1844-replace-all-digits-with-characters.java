class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<s.length();i++){
            if(i % 2 != 0){
                char ch = s.charAt(i);
                int x = s.charAt(i-1) - '0';
                sb.append((char)(ch + x));
            }
            else{
                char ch =s.charAt(i);
                sb.append(ch);
            }
        }
        return sb.toString();
    }
}