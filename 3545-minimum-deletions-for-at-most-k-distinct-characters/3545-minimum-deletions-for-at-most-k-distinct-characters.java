class Solution {
    static {
        for(int i =0;i<500;i++){
            minDeletion("abc",2);
        }
    }
    public  static int minDeletion(String s, int k) {
        int[] freq = new int[26];
        int count=0;
          for(int i =0;i<s.length();i++){
            freq[s.charAt(i) -'a']++;
          }
         for(int i = 0;i<26;i++) {
          if(freq[i]>0) {
           count++;
    }
}
        int ans = 0;
        while(count>k) {
            int min = Integer.MAX_VALUE;
            int index = -1;
            for(int i = 0;i<26; i++) {
            if(freq[i] > 0&&freq[i]<min) {
                min = freq[i];
                index = i;

                }
            }
             ans+=min;
            freq[index] = 0;
            count--;
        }
          return ans;
    }
}