class Solution {
    public int compress(char[] chars) {
        int i=1;int j=0;
        int count = 1;
        while(i<chars.length){
            if(chars[i]==chars[i-1]){
                count++;
            }else{
                chars[j++] = chars[i-1];
                if(count>1){
                    for(char c : Integer.toString(count).toCharArray()){
                        chars[j++] = c;
                    }
                    
                }
                count=1;
            }
            i++;
        }
        chars[j++] = chars[i-1];
        if(count>1){
            for(char c : Integer.toString(count).toCharArray()){
                chars[j++] = c;
            }
        }        
        return j;
    }
}