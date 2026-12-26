class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Collections.sort(bulbs);
        List<Integer> ans = new ArrayList<>();
        int count = 1;
        for(int i=1;i<bulbs.size(); i++) {
            if(bulbs.get(i)==bulbs.get(i-1)) {
                count++;
            } else {
                if(count%2!= 0) {
                    ans.add(bulbs.get(i-1));
                }
                count = 1;
            }
        }

        if(count%2!= 0) {
            ans.add(bulbs.get(bulbs.size()-1));
        }

        return ans;
    }
}