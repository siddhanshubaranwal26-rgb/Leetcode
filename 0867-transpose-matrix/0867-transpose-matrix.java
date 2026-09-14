class Solution {
    public int[][] transpose(int[][] a) {
        int row=a.length;
        int col=a[0].length;
        int[][] b= new int[col][row];
       for(int j=0;j<b.length;j++){
           for(int i=0;i<b[0].length;i++){
              b[j][i]=a[i][j];
           }
        }
       return b;
    }
}