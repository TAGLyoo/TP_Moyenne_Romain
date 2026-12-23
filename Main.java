public class Main {
    public static void main(String[] args) {
        double[] notes = {12, 8, 15, 11};
        double somme = 0;

        for (int i = 0; i < notes.length; i++) {
            System.out.println(notes[i]);
            somme = somme + notes[i];
        }

        System.out.println("Somme : " + somme);
    }
}