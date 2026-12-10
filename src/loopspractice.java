//Loops with arrays

public class loopspractice {
    public static void main(String[] args){
        int marks[] = new int[4];
        marks[0]=4;
        marks[1]=6;
        marks[2]=8;
        marks[3]=9;

        double average = 0;
        int sum = 0;

        for (int i=0;i<4;i++)
        {
            sum = sum + marks[i];
        }
        average = (double) sum / marks.length;
        System.out.println  (average);
    }
}
