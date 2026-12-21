class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        int n = hand.length;
        if(n%groupSize!=0)return false;
        Map<Integer,Integer> map = new HashMap<>();
        for(int h: hand){
            map.put(h,map.getOrDefault(h,0)+1);
        }
        Arrays.sort(hand);
        for(int h : hand){
            if(map.get(h)==0)continue;

            for(int i =0;i<groupSize;i++){
                int curCard = h+i;
                int curCount = map.getOrDefault(curCard,0);
                if(curCount==0)return false;
                map.put(curCard,curCount-1);
            }
        }
        return true;
    }
}
