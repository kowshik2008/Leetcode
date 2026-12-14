class Solution {
    public int[] findDegrees(int[][] matrix) {
      int c=0;
      int n=matrix.length;
      int[] arr=new int[n];
      for(int i=0;i<n;i++){
        c=0;
        for(int j=0;j<n;j++){
            c+=matrix[i][j];
        }
        arr[i]=c;
      } 
      return arr; 
    }
}