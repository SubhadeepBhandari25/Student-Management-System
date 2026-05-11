public class Student {

    static int count = 0;
    final int DEFAULT_MARKS = 0;

    private int id;
    private String name;
    private float marks;

    Student() {
        count++;
        this.id = count;
        this.name = "Unknown";
        this.marks = DEFAULT_MARKS;
    }

    Student(String name, float marks) {
        count++;
        this.id = count;
        this.name = name;
        this.marks = marks;
    }

    public int getId() {
        return id;
    }

    public float getMarks() {
        return marks;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setMarks(float marks) {
        this.marks = marks;
    }

    public void display() {
        System.out.println("┌─────────────────────────────────────┐");
        System.out.println("│ ID: " + String.format("%-4d", id) + "  Name: " + String.format("%-15s", name) + " │");
        System.out.println("│ Marks: " + String.format("%.1f", marks) + "                         │");
        System.out.println("│ Grade: " + getGrade((int)marks) + "                           │");
        System.out.println("└─────────────────────────────────────┘");
    }

    public String getGrade(int marks) {
        if (marks >= 90) {
            return "A";
        } else if (marks >= 75) {
            return "B";
        } else if (marks >= 50) {
            return "C";
        } else {
            return "Fail";
        }
    }

    public String getGrade(float marks) {
        if (marks >= 90.0f) {
            return "A";
        } else if (marks >= 75.0f) {
            return "B";
        } else if (marks >= 50.0f) {
            return "C";
        } else {
            return "Fail";
        }
    }
}