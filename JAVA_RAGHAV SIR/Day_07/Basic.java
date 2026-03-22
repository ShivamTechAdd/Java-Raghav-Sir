package Day_07;
public class Basic {
    public static void main(String[] args) {
    int[][] arr=new int[3][3];
        int m=arr.length;
        int n=arr[0].length;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                System.out.print(arr[i][j]);
            }
        }
        System.out.println();

        //row with max sum

        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9},
            {10, -2, 3}
        };

        int maxSum = Integer.MIN_VALUE;
        int rowIndex = -1;

        for (int i = 0; i < matrix.length; i++) {
            int sum = 0;
            for (int j = 0; j < matrix[i].length; j++) {
                sum += matrix[i][j];
            }

            if (sum > maxSum) {
                maxSum = sum;
                rowIndex = i;
            }
        }

        System.out.println("Row with max sum: " + rowIndex);
        System.out.println("Max sum = " + maxSum);

        //fin min of max element in each row
        
        int[][] Matrix1= {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9},
            {10, -2, 3}
        };

        int minNo = Integer.MAX_VALUE;

        for (int i = 0; i < matrix.length; i++) {
            int min = Integer.MAX_VALUE;
            for (int j = 0; j < matrix[i].length; j++) {
                if(min>Matrix1[i][j]){
                    min=Matrix1[i][j];
                }
            }
            if(minNo>min) minNo=min;
        }
        System.out.println("The min of max among all rows is: "+minNo);

        //column wise printing
         int[][] Matrix2= {
            {1, 22, 3},
            {4, 52, 6},
            {70, 8, 29},
            {10, -20, 3}
        };

        for(int j=0;j<Matrix2[0].length;j++){
            System.out.print("Col-> "+j+" :" );
            for(int i=0;i<matrix.length;i++){
                System.out.print(Matrix2[i][j]+" ");
            }
            System.out.println();
        }

        System.out.println();

        //for each loop Mtrix2
        for(int i=0;i<Matrix2.length;i++){
            for(int ele:Matrix2[i]){
                System.out.print(ele+" ");
            }
            System.out.println();
        }

        System.out.println();

        //for each outer side as well
        for(int[] a:Matrix2){
            for(int ele:a){
                System.out.print(ele+" ");
            }
            System.out.println();
        }

        System.out.println();

        //snack pattern
        for(int i=0;i<Matrix2.length;i++){
            if(i%2==0){
                for(int j=0;j<Matrix2[i].length;j++){
                    System.out.print(Matrix2[i][j]+" ");
                }
            } 
            else{
                for(int j=Matrix2[i].length-1;j>=0;j--){
                    System.out.print(Matrix2[i][j]+" ");
                }
            }
            System.out.println();
        }

        System.out.println();
        
        //Transpose
         int[][] arr1 = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        int n1=arr1.length;

         for (int i = 0; i < n1; i++) {
            for (int j = 0; j < n1; j++) {
                System.out.print(arr1[i][j]+" ");
            }
            System.out.println();
        }

        System.out.println();

        // compute transpose
        for (int i = 0; i < n1; i++) {
            for (int j = 0; j <=i; j++) {
                int temp=arr1[i][j];
                arr1[i][j]=arr1[j][i];
                arr1[j][i]=temp;
            }
        }

        System.out.println("Transpose matrix:->");
        for (int i = 0; i < n1; i++) {
            for (int j = 0; j <n1; j++) {
                System.out.print(arr1[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println();
    }
}
