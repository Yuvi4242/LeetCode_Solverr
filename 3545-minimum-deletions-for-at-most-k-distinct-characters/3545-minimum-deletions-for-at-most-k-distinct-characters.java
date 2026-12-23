class Solution {
    public int minDeletion(String s, int k) {
        int[]cnt=new int[26];
        for(char ch:s.toCharArray()){
            cnt[ch-'a']++;
        }
        Arrays.sort(cnt);
        return Arrays.stream(cnt,0,26-k).sum();
    }
}