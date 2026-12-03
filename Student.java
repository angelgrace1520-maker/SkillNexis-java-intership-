class Student {
    String name;
    int marks;
    int rollno;

    void display() {
        System.out.println("Student Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println("Roll Number: " + rollno);
    }

    public static void main(String[] args) {
        Student s = new Student();

        s.name = "Angel";
        s.marks = 90;
        s.rollno = 101;

        s.display();
    }
}