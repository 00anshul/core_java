package array;
public class pattern3 {
    public static void main(String[] args) {
        int row=3;
        int col=3;
        int val=1;
        int[][] a=new int[row][col];
        for(int i = 0;i<row;i++){
            if(i%2==0)
            for(int j=0;j<col;j++){
                
                    a[i][j]=val++;
            
            }
            if(i%2!=0)
            for(int j=col-1;j>=0;j--){
                
                    a[i][j]=val++;
            
            }
        }

        for(int i = 0;i<row;i++){
            for(int j=0;j<col;j++){
                System.out.print(a[i][j]);
            }
            System.out.println();
            
        }
    }
}
