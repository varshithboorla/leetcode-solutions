class Solution {
    public String mergeAlternately(String word1, String word2) {
        StringBuilder sb = new StringBuilder();
        int i=0;
        for(i=0;i<word1.length() && i<word2.length();i++){
            sb.append(word1.charAt(i));
            sb.append(word2.charAt(i));
        }
        if(i<word1.length())sb.append(word1.substring(i,word1.length()));
        else if(i<word2.length())sb.append(word2.substring(i,word2.length()));
        return sb.toString();
    }
}