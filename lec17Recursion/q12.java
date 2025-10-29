package lec17Recursion;

public class q12 {
    public static int placeTiles(int n, int m){
        if (n==m){
            return 2;
        }
        if (n<m){
            return 1;
        }
        //vertically
        int verticalPlace = placeTiles(n-m, m);
        //horizontal
        int horiPlace = placeTiles(n-1, m);
        return verticalPlace+horiPlace;
    }

    public static void main(String args[]){
        int n=4,m=2;
        System.out.println(placeTiles(n, m));
    }

    
}
