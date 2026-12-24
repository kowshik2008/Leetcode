class Solution {
    public int[][] construct2DArray(int[] original, int m, int n) {
       int[][] arr=new int[m][n];
       if(m*n==original.length){
        for(int i=0;i<original.length;i++){
                arr[i/n][i%n]=original[i];
            
        }
       }
       else return new int[0][]; 
       return arr;
    }
}