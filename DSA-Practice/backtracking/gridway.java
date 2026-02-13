

public class gridway {
    public static int gridWays(int i, int j, int n, int m){
        //base case
        if(i == n-1 && j == m-1){// count for last cell
            return 1;

        }else if(i == n || j == n){ // boundary cross condn
            return 0;

        }
        int W1 = gridWays(i+1, j, n, m);
        int W2 = gridWays(i, j+1, n, m);
        return W1 + W2;

    }       
    public static void main(String[] args) {
        int n = 3, m = 3;
        System.out.println(gridWays(0, 0, n, m));
    }
    
}
