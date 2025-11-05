public abstract class Student {
    private String name;
    private String RegNumber;
    private String Level;

    public Student(String name, String RegNumber, String Level) {
        this.name = name;
        this.RegNumber = RegNumber;
        this.Level = Level;
    }

    // Ajouter le paramètre double[] marks
    public abstract void ShowDetails(double[] marks);

    public double calculateAverage(double[] marks){
        if (marks.length == 0) {
            return 0;
        }
        double somme = 0;
        for (double note : marks) {
            somme += note;
        }
        return somme / marks.length;
    };

    public String getName() {
        return name;
    }
    public String getRegNumber() {
        return RegNumber;
    }
    public String getLevel() {
        return Level;
    }
}