package exercice02;

public class TestTripletH {
    public static void main(String[] args) {
        // Triplet hétérogène : Integer, String, Double
        TripletH<Integer,String,Double> th = new TripletH<>(42, "Answer", 3.14);
        th.affiche();  // TripletH : [42, Answer, 3.14]

        // Exemple avec des objets métiers
        TripletH<String, Integer, Boolean> th2 = new TripletH<>("Alice", 30, true);
        th2.affiche();  // TripletH : [Alice, 30, true]

        // Accès aux éléments
        System.out.println("Premier élément de th : " + th.getPremier());
        System.out.println("Troisième élément de th2 : " + th2.getTroisieme());
    }
}
