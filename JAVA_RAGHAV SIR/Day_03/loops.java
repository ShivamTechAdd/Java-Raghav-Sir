package Day_03;
import java.util.*;

public class loops {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        // int n=sc.nextInt();
        for(int i=65;i<=90;i++){
            System.out.print((char)i +"->"+i);
        }
        //Pattern Printing
        System.out.println();
        //---01
        System.out.print("Enetr n:-");
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
            for(int j=65;j<65+n;j++){
                System.out.print((char)j+" ");
            }
            System.out.println();
        }

        System.out.println();
        //---------02 pattern
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                System.out.print(i+" ");
            }
            System.out.println();
        }

        System.out.println();
        //-------pattern
        for(int i=0;i<n;i++){
            for(int j=0;j<=i;j++){
                System.out.print("* ");
            }
            System.out.println();
        }

        System.out.println();

        //---------pattern 03

        for (int i=1;i<=n;i++) {
            for(int j=1;j<=n-i+1;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println();
        //___pattern 04
        System.out.print("Enetr m:- ");
        int m=sc.nextInt();

        for(int i=1;i<=n;i++) {
            for(int j=1;j<=m;j++){
                if(i==1 || i==n || j==1 || j==m){
                    System.out.print("* ");
                }
                else System.out.print("  ");
            }
            System.out.println();
        }

        
    }
}
