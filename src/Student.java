public class Student {
    private String id;
    private String name;
    private int age;
    private String dept;
    private String email;

    public Student(String id, String name, int age, String dept, String email) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.dept = dept;
        this.email = email;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getDept() { return dept; }
    public String getEmail() { return email; }
}
