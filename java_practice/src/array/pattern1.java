package array;
public class pattern1 {
    public static void main(String[] args) {
        int row=3;
        int col=3;
        int[][] a=new int[row][col];
        for(int i = 0;i<row;i++){
            for(int j=0;j<col;j++){
                if((j%2!=0&&i%2!=0) || (i%2==0&&j%2==0)){
                    a[i][j]=1;
                }
                else{
                   a[i][j]=0; 
                }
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
