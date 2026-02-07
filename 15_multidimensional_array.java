// #29 MULTIDIMENSIONAL ARRAY

// each element in the multidimensional array is an array also

class multidimensional {
    public static void main(String[] args) {

        int num[][] = new int [3][4]; // 1 multiarray with 3 elements, which are arrays with 4 elements each

        for (int i=0;i<3;i++)
        {
            for (int j=0;j<4;j++)
            {
                num[i][j] = (int)(Math.random() * 100); // type casting, double to int, .random gives point values, eg 0.46
            }                                           // multiply by 10 for single digit
        }

        for (int i=0;i<3;i++)
        {
            for (int j=0;j<4;j++)
            {
                System.out.print(num[i][j] + " ");
            }
            System.out.println();
        }

        // enhanced for loop
        // e.g. int[][] num = {
        //     {1, 2, 3},
        //     {4, 5, 6}
        // };
        // will produce:
        // 1 2 3
        // 4 5 6
        for (int row[] : num) // “for each row in the array 'num' ”
        {
            for (int element : row) // “for each element in the row”
            {
                System.out.print(element + " ");
            }
            System.out.println();
        }
    }
}