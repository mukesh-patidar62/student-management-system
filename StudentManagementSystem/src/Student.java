public class Student extends Person {
    private String course;
    private double marks;

    public Student(int id, String name, int age, String course, double marks) {
        super(id, name, age);
        this.course = course;
        this.marks = marks;
    }

    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }
    public void setMarks(double marks) { this.marks = marks; }

    @Override
    public String details() {
        return String.format("ID: %d | Name: %s | Age: %d | Course: %s | Marks: %.2f",
                getId(), getName(), getAge(), course, marks);
    }

    public String toFileLine() {
        return getId() + "," + getName() + "," + getAge() + "," + course + "," + marks;
    }

    public static Student fromFileLine(String line) {
        String[] p = line.split(",");
        return new Student(Integer.parseInt(p[0]), p[1], Integer.parseInt(p[2]),
                p[3], Double.parseDouble(p[4]));
    }
}
