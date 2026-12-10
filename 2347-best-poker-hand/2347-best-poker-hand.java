class Solution {
    public String bestHand(int[] ranks, char[] suits) {
        boolean flush = true;
        for(int i=0;i<suits.length - 1;i++){
            if(suits[i] != suits[i+1]){
                flush = false;
                break;
            }
        }
        int[] freq = new int[14];
        for(int i=0;i<ranks.length;i++){
            freq[ranks[i]]++;
        }
        int max_freq = 0;
        for(int i=0;i<freq.length;i++){
            max_freq = Math.max(max_freq,freq[i]);
        }
        if(flush){
            return "Flush";
        }
        else if(max_freq >= 3){
            return "Three of a Kind";
        }
        else if(max_freq == 2){
            return "Pair";
        }
        return "High Card";
    }
}