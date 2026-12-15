class Student{
    int rollNo;
    String name;
    int enrollmentNo;
}
public class arraysofobject {
    public static void main(String[]args){

        Student s1 = new Student();
        s1.rollNo = 1;
        s1.name = "Aryan Ketkar";
        s1.enrollmentNo = 123;

        Student s2 = new Student();
        s2.rollNo = 2;
        s2.name = "Ashish Prasad Gupta";
        s2.enrollmentNo = 143;

        Student student[] = new Student[2];
        student[0] = s1;
        student[1] = s2;
//      student[2] = s1;
//When here we print s1 we will get Student@8efb846. So to solve this problem
//      System.out.println(s1);
//You can either write
//        System.out.println(s1.name + ":" + s1.rollNo);
//or
        for(int i=0;i< student.length;i++){
            System.out.println(student[i].name + ":" + student[i].rollNo);
        }

//You can even use enhanced for loop
        for(Student stud : student){
            System.out.println(stud.name + ":" + stud.rollNo);
        }
    }
}
