class Solution {
    public int secondHighest(String s) {
        ArrayList<Integer> arr = new ArrayList<>();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(Character.isDigit(ch)){
                arr.add(ch - '0');
            }
        }
        int max = -1;
        int sec = -1;
        for(int i=0;i<arr.size();i++){
            if(arr.get(i) > max){
                sec = max;
                max = arr.get(i);
            }else if(arr.get(i) <  max && arr.get(i)  > sec){
                sec = arr.get(i);
            }
        }
        return sec;
    }
}