// # JAGGED AND 3D ARRAYS

// jagged array = array with n elements, which are arrays with different number of elements each
// 3D array = array with n elements, which are arrays with m elements, which are also arrays with o elements

class jagged_and_3D_array {
    public static void main(String[] args) 
    {
        int num[][] = new int [3][];

        num[0] = new int[3]; // setting the sizes of each array in the multidimensional array
        num[1] = new int[4];
        num[2] = new int[2];

        for (int i=0;i<num.length;i++)
            {
                for (int j=0;j<num[i].length;j++)
                {
                    num[i][j] = (int)(Math.random() * 100);
                }
            }

        for (int n[] : num) // enhanced for loop
        {
            for (int m : n)
            {
                System.out.print(m + " ");
            }
            System.out.println();
        }
    }
}

// #31 DRAWBACKS OF ARRAY

// array size is fixed

// traversing array consumes time

// all elements in an array must be of the same type

// 