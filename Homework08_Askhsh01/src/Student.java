public class Student {
    private String name , AM , surname;
    private double grade;

    public Student(String AM, String name, String surname, double grade) {
        this.name = name;
        this.AM = AM;
        this.surname = surname;
        this.grade = grade;
    }

    public String getName () {
        return name;
    }

    public String getAM () {
        return AM;
    }

    public String getSurname () {
        return surname;
    }

    public double getGrade () {
        return grade;
    }

    public String toString () {
        return "Name: " + name + " Surname: " + surname + " AM: " + AM + " Grade: " + grade;
    }
}
