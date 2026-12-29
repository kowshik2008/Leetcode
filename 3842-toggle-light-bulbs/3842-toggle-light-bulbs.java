class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> li=new ArrayList<>();
        int c=0;
        Collections.sort(bulbs);
        // for(int i=0;i<bulbs.size();i++){
        //     for(int j=i+1;j<bulbs.size();j++){
        //     if(bulbs.get(i)==bulbs.get(j)){
        //     bulbs.remove(j);
        //     c++;
        //     }
        //     }
        //     if(c>0)
        //     bulbs.remove(i);
        //     c=0;
            
        // }
        for(int i=0;i<bulbs.size();i++){
           c=1;
            for(int j=i+1;j<bulbs.size();j++){
                if(bulbs.get(i)==bulbs.get(j)){
                c++;
                bulbs.remove(j);
                j--;
                }
            }
            if(c%2!=0)
            li.add(bulbs.get(i));
        }
        return li;
    }
}