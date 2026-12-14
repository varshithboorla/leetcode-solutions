class Solution {
    public int maxVowels(String s, int k) {
        if(s.length()<=k){
            int vowels = 0;
            for(int i=0;i<s.length();i++){
                char lower = s.charAt(i);
                if(lower == 'a' || lower == 'e' || lower == 'i' || lower == 'o' || lower == 'u'){
                    vowels++;
                }
            }
            return vowels;
        }
        int max = 0;
        for(int i=0;i<k;i++){
            char lower = s.charAt(i);
            if(lower == 'a' || lower == 'e' || lower == 'i' || lower == 'o' || lower == 'u'){
                max++;
            }
        }
        int count=max;
        for(int i=1;i<s.length()-1;i++){
            if(i+k>s.length())break;
            char lower = s.charAt(i-1);
            if(lower == 'a' || lower == 'e' || lower == 'i' || lower == 'o' || lower == 'u'){
                count--;
            }
            
            char h = s.charAt(i+k-1);
            if(h == 'a' || h == 'e' || h == 'i' || h == 'o' || h == 'u'){
                count++;
            }
            System.out.print(count+" ");
            max = Math.max(count,max);
        }
        return max;
    }
}