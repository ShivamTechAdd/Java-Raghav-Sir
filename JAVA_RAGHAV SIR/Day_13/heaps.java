import java.util.Arrays;

class Student implements Comparable<Student> {
    String name;
    int rno;
    double cgpa;

    public Student(String name, int rno, double cgpa) {
        this.name = name;
        this.rno = rno;
        this.cgpa = cgpa;
    }

    // sorting based on name
    public int compareTo(Student s) {
        return this.name.compareTo(s.name);
        //  return Double.compare(this.cgpa, s.cgpa);
        // return (int)(this.cgpa - s.cgpa);
    }
}

public class heaps {
    public static void main(String[] args) {

        Student s1 = new Student("Adarsh", 20, 8.5);
        Student s2 = new Student("Shivam", 21, 7.5);
        Student s3 = new Student("Ankit", 22, 9.5);
        Student s4 = new Student("Gopi", 25, 8.9);
        Student s5 = new Student("Raghav", 28, 9.8);
        Student s6 = new Student("Madhav", 29, 8.7);

        Student[] arr = {s1, s2, s3, s4, s5, s6};

        Arrays.sort(arr); // WORKS

        for (Student s : arr) {
            System.out.println(s.name + " " + s.rno + " " + s.cgpa);
        }
    }
}
