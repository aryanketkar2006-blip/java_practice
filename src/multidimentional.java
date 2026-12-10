public class multidimentional {
    public static void main(String[] args){
            //Meaning we have a big array called nums who has 3 smaller arrays in it with 4 elements each
        int sum = 0;
        int max;

        int[][] nums ={
                {5, 332, 534, 54},
                {4234, 34, 34, 2},
                {34, 67, 34, 234}
                 };
        max = nums[0][0];
        for (int i=0; i< nums.length;i++){
            for (int j=0; j<nums[i].length;j++){
                System.out.print(nums[i][j] + " ");
                sum = sum + nums[i][j];
                if(nums[i][j]>max){
                    max = nums[i][j];
                }
            }


            System.out.println( );
        }
        System.out.println(sum);
        System.out.println(max);
        }
    }
