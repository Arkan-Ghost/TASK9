public class BachelorStudent extends Student {
    String Program;

    public BachelorStudent(String name, String RegNumber, String Level, String Program) {
        super(name, RegNumber, Level);
        this.Program = Program;
    }

    public void ShowDetails(double[] marks){
        System.out.println("Student name: " + getName());
        System.out.println("Student Reg Number: " + getRegNumber());
        System.out.println("Student Level: " + getLevel());
        System.out.println("Program: " + Program);
        System.out.println("Average: " + calculateAverage(marks));
    }
}