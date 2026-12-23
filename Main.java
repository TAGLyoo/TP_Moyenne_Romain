public class Main {
    public static void main(String[] args) {
        double[] notes = {12, 8, 15, 11};
        double somme = 0;

        for (int i = 0; i < notes.length; i++) {
            System.out.println(notes[i]);
            somme = somme + notes[i];
        }

        double moyenne = somme / notes.length;
	System.out.println("Moyenne : " + moyenne + "/20");
	if (moyenne >= 10) {
    System.out.println("Moyenne atteinte");
} else {
    System.out.println("Moyenne non atteinte");
}
    }
}