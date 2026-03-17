package classlearn;

public class Student {
    int math;
    int eng;
    int hindi;

    void avg(int math, int eng, int hindi){
        int avg = (math + eng + hindi) / 3;
        System.out.println("Avg of marks: " + avg);
    }

    public static void main(String[] args){
        Student s1 = new Student();
        s1.avg(50, 20, 45);
    }
}
