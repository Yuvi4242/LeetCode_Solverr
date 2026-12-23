class Solution {
    public String shiftingLetters(String s, int[] shifts) {
        // char[]a=s.toCharArray();
        // for(int i=0;i<shifts.length;i++){
        //     int sum=0;
        //     for(int j=i;j<shifts.length;j++){
        //         sum+=shifts[j];
        //     }
        //     a[i]=(char)('a'+(a[i]-'a'+sum%26)%26);
        // }
        // return new String(a);

        char []a=s.toCharArray();
        int sum=0;
        for(int i=shifts.length-1;i>=0;i--){
            sum=(sum+shifts[i])%26;
            a[i]=(char)('a'+(a[i]-'a'+sum)%26);
        }
        return new String(a);
    }
}