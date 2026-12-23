class Solution {
    public int countGoodRectangles(int[][] rectangles) {
        int c=0;
        int max=0;
        int[] arr=new int[rectangles.length];
        for(int i=0;i<rectangles.length;i++){
            for(int j=0;j<1;j++){
                if(rectangles[i][j]<rectangles[i][j+1])
                arr[i]=rectangles[i][j];
                else
                arr[i]=rectangles[i][j+1];
            }
            if(max<arr[i])
            max=arr[i];
        }
        for(int i=0;i<arr.length;i++){
            if(arr[i]==max)
            c++;
        }
        return c;
    }
}