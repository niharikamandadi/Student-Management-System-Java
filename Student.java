public class Student {
    int id;
    String name;
    int age;
    String branch;

    public Student(int id, String name, int age, String branch) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.branch = branch;
    }

    public void display() {
        System.out.println("ID: " + id +
                ", Name: " + name +
                ", Age: " + age +
                ", Branch: " + branch);
    }
}
