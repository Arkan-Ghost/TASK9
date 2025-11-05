public class PHDStudent extends Student {
    String TopicResearch;

    public PHDStudent(String name, String RegNumber, String Level, String TopicResearch) {
        super(name, RegNumber, Level);
        this.TopicResearch = TopicResearch;
    }

    // AJOUTER le paramètre double[] marks
    public void ShowDetails(double[] marks){
        System.out.println("Student name: " + getName());
        System.out.println("Student Reg Number: " + getRegNumber());
        System.out.println("Student Level: " + getLevel());
        System.out.println("Student Topic Research: " + TopicResearch);
        // AJOUTER le paramètre marks à calculateAverage
        System.out.println("Average: " + calculateAverage(marks));
    }
}