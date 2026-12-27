class Solution {
    public int[] deckRevealedIncreasing(int[] deck) {
        Queue<Integer> q= new LinkedList<>();
        Arrays.sort(deck);
            for(int i=0;i<deck.length; i++) {
            q.add(i);
        }

         int[] ans = new int[deck.length];
        for(int i=0;i<deck.length;i++) {
            int index=q.remove();
            ans[index]=deck[i];
            if(!q.isEmpty()) {
                q.add(q.remove());
            }
        }
        return ans;
    }
}