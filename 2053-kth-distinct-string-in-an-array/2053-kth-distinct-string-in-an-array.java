class Solution {
    public String kthDistinct(String[] arr, int k) {
        ArrayList<String> strings=new ArrayList<>();
        ArrayList<Integer> freqs=new ArrayList<>();
        for(int idx=0;idx<arr.length;idx++){
            if(strings.contains(arr[idx])){
                int listIdx=strings.indexOf(arr[idx]);
                freqs.set(listIdx,freqs.get(listIdx)+1);
            }
            else{
                strings.add(arr[idx]);
                freqs.add(1);
            }
        }

        int counter=1;
        for(String key:strings){
            int idx=strings.indexOf(key);
            if(freqs.get(idx)==1){
                if(counter==k) return key;
                counter++;
            }
        }
        return "";
    }
}