public class MasterStudent extends Student {
    String specialisation;

    public MasterStudent(String name, String RegNumber, String Level, String specialisation) {
        super(name, RegNumber, Level);
        this.specialisation = specialisation;
    }

    // CORRECTION : Supprimer le 'e' de ShareDetails et garder le paramètre
    public void ShowDetails(double[] marks){
        System.out.println("Student name: " + getName());
        System.out.println("Student Reg Number: " + getRegNumber());
        System.out.println("Student Level: " + getLevel());
        System.out.println("Student Specialisation: " + specialisation);
        System.out.println("Average: " + calculateAverage(marks));  // CORRECTION : 'marks' au lieu de 'mave'
    }
}