class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
      ArrayList<Boolean> li=new ArrayList<>();
      int[] arr=candies.clone();
      Arrays.sort(arr);
     // int max=candies.INTEGER_MAX_value;
      for(int i=0;i<candies.length;i++){
        if(candies[i]+extraCandies>=arr[arr.length-1])
        li.add(true);
        else li.add(false);
      } 
      return li;  
    }
}