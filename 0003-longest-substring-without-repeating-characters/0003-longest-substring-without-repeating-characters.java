class Solution {
    public int lengthOfLongestSubstring(String s) {
        int max = 0;
        int n=s.length();
        for (int i = 0; i<n; i++) {
            int count = 0;
           for(int j = i ; j<n ; j++){
            char ch = s.charAt(j);
            if(s.substring(i,j).indexOf(ch)==-1){
                count++;
            }
            else{
                break;
            }
           }
           if(max<count) max = count;
        }
        return max;
    }
}