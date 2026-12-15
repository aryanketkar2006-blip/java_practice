// By math.random
//
//public class jaggedarray {
//    public static void main(String[] args){
//        int nums[][] = new int[3][];
//        nums[0] = new int[3];
//        nums[1] = new int[6];
//        nums[2] = new int[3];
//
//        for (int i=0; i< nums.length;i++){
//            for (int j=0;j<nums[i].length;j++){
//                nums[i][j] = (int)(Math.random()*10);
//                System.out.print(nums[i][j] + " ");
//            }
//        }
//        System.out.println( );
//    }
//}

// By self assining

public class jaggedarray {
    public static void main(String[] args) {
        int nums[][] = new int[3][];
        nums[0] = new int[3];
        nums[1] = new int[5];
        nums[2] = new int[4];

        nums[0][0] = 5;
        nums[0][1] = 456;
        nums[0][2] = 6;
        nums[1][0] = 24;
        nums[1][1] = 17;
        nums[1][2] = 24;
        nums[1][3] = 89;
        nums[1][4] = 35;
        nums[2][0] = 766;
        nums[2][1] = 34;
        nums[2][2] = 6978;
        nums[2][3] = 78;

        for (int i = 0; i < nums.length; i++) {
            for (int j = 0; j < nums[i].length; j++) {
                System.out.print(nums[i][j] + " ");
            }
        }
            System.out.println();

        for (int n[]:nums){
            for (int m:n){
                System.out.print(m + " ");
            }
        }
        System.out.println();
    }
}


