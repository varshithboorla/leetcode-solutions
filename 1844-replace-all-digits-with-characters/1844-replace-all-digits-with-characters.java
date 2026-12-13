class Solution {
    public String replaceDigits(String s) {
        StringBuilder sc = new StringBuilder();
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)>='0'&&s.charAt(i)<='9') {
                char cc =(char)(s.charAt(i-1)+(s.charAt(i)-'0'));
                sc.append(cc);
                continue;
            }
            sc.append(s.charAt(i));
        }
        return sc.toString();
    }
}