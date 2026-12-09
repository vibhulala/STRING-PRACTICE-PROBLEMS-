/** 
class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        int time=0;
        for(int i=0; i<tickets.length; i++){
            if(i <= k){
                time += Math.min(tickets[i] , tickets[k]);
            }else{
                time += Math.min(tickets[i], tickets[k]-1);
            }
        }
        return time;
    }
}*/

// using queue
class Solution{
    public int timeRequiredToBuy(int[] tickets, int k){
        Queue<Integer> q = new LinkedList<>();

        // pushing all person in queue
        for(int i=0; i<tickets.length; i++){
            q.offer(i);
        }

        int time=0;
        while(!q.isEmpty()){
            int person = q.poll();

            tickets[person]--;
            time++;

            // condition for target person if his tickets are finished
            if(person == k && tickets[person] == 0){
                return time;
            }

            if(tickets[person] > 0){
                q.offer(person);
            }
        }
        return time;
    }
}