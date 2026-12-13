//public class multidimentional {
//    public static void main(String[] args){
//            //Meaning we have a big array called nums who has 3 smaller arrays in it with 4 elements each
//        int sum = 0;
//        int max;
//        int[][] nums ={
//                {5, 332, 534, 54},
//                {4234, 34, 34, 2},
//                {34, 67, 34, 234}
//                 };
//        max = nums[0][0];
//        for (int i=0; i< nums.length;i++){
//            for (int j=0; j<nums[i].length;j++){
//                System.out.print(nums[i][j] + " ");
//                sum = sum + nums[i][j];
//                if(nums[i][j]>max){
//                    max = nums[i][j];
//                }
//            }
//            System.out.println( );
//        }
//        System.out.println(sum);
//        System.out.println(max);
//        }
//    }



//You are given the following 2D array representing marks obtained by students in three subjects:
//Using nested for loops, calculate:
//1. Print all elements of the array in matrix format.
//2. Calculate the sum of all elements.
//3. Find the largest element.
//4. Find the smallest element.
//5. Calculate the average of all elements.
public class multidimentional {
    public static void main(String[] args) {

        int[][] marks = {
                {78, 85, 92},
                {65, 89, 74},
                {90, 95, 88}
        };
        int sum = 0;
        int largest = marks[0][0];
        int smallest = marks[0][0];
        double avg = 0;

        for (int i=0; i<marks.length;i++){
            for(int j=0; j<marks[i].length;j++){
                System.out.print(marks[i][j] + " ");
                sum = sum + marks[i][j];
                if (marks[i][j] > largest){
                    largest = marks[i][j];
                }
                if (marks[i][j] < smallest){
                    smallest = marks[i][j];
                }
            }
            System.out.println( );
        }
        avg = (double) sum / (marks.length * marks[0].length);
        System.out.println("Sum of all the elements in the matrix is " + sum);
        System.out.println("The largest element of the martix is " + largest);
        System.out.println("The smallest element of the martix is " + smallest);
        System.out.println("The average of the martix is " + avg);
    }
}





