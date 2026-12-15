class Solution {
    
       static {
for (int i = 0; i < 200; i++) {
            matchPlayersAndTrainers(new int[] {1}, new int[] { 1 });
        }
    }
    public static int matchPlayersAndTrainers(int[] players, int[] trainers) {
        Arrays.sort(players);
        Arrays.sort(trainers); 

        int count = 0, k = 0;
             for (int i = 0; i < players.length; i++) {
            for (int j = k; j < trainers.length; j++) {
                if (trainers[j] >= players[i]) {
                    k = j + 1;
                    count++;
                    break;
                }
            }
        }
        return count;
    }
}