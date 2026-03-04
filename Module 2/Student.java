class Student {
    int id;
    String name;
    double marks;
    Student() {
        id = 101;
        name = "adam";
        marks = 86.7;
    }
    Student(int i, String n, double m) {
        id = i;
        name = n;
        marks = m;
    }
    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
    }
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student(102, "bob", 96.2);
        s1.display();
        s2.display();
    }
}