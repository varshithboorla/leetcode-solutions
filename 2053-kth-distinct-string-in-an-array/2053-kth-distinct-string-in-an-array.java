class Solution {
    public String kthDistinct(String[] arr, int k) {
        if(arr.length<k) return "";
        ArrayList<String> list = new ArrayList<>();
        ArrayList<String> dupli = new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            if(list.contains(arr[i])){
                dupli.add(arr[i]);
                list.remove(arr[i]);
            }else if(!list.contains(arr[i])&&!dupli.contains(arr[i])){
                list.add(arr[i]);
            }
        }
        if(list.size()<k) return "";
        return list.get(k-1);
    }
}