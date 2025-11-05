public class Main {
    public static void main(String[] args) {

        double[] bachelorNotes = {12, 15, 14};
        double[] masterNotes = {14, 16, 18};
        double[] phdNotes = {15, 17, 19};  // Corriger le nom de la variable

        PHDStudent phd = new PHDStudent("Kana", "24/1618/BIT-S", "PHD","BLOCKCHAIN");
        MasterStudent Mst = new MasterStudent("Tatu", "25/7263/BIT-S","Masters","AI");
        BachelorStudent Bsc = new BachelorStudent("Jesus", "22/UG/253/BIT-S","Bachelors","Bio Technology");

        Bsc.ShowDetails(bachelorNotes);
        System.out.println();
        Mst.ShowDetails(masterNotes);
        System.out.println();
        phd.ShowDetails(phdNotes);  // Utiliser la variable correcte

    }
}