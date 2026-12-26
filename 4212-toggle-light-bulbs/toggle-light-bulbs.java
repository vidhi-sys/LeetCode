class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer>  ans= new ArrayList<>();
        HashMap<Integer,Integer> map= new HashMap<>();
        int n=bulbs.size();
        for(int i: bulbs){
            map.put(i,map.getOrDefault(i,0)+1);


        }
        for(int number:map.keySet()){
            if(map.get(number)%2!=0){
                ans.add(number);
            }
        }
        Collections.sort(ans);
        return ans;

        
    }
}