package exercice01;


public class TestTriplet {
    public static void main(String[] args) {
        // Triplet d'entiers
        Triplet<Integer> tInt = new Triplet<>(1, 2, 3);
        tInt.affiche();  // Triplet : [1, 2, 3]

        // Swap des deux premiers éléments
        Triplet<Integer> tIntSwapped = tInt.swap();
        tIntSwapped.affiche(); // Triplet : [2, 1, 3]

        // Triplet de chaînes
        Triplet<String> tStr = new Triplet<>("A", "B", "C");
        tStr.affiche();  // Triplet : [A, B, C]

        // Utilisation des getters
        System.out.println("Second élément de tInt : " + tInt.getSecond());
    }
}
