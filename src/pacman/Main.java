package pacman;

public class Main {
    public static void main(String[] args) {
        String grille = "XXXXX" +
                        "X   X" +
                        "X X X" +
                        "X   X" +
                        "XXXXX";

        Plateau p = Plateau.aPartirDeTexte(grille);
        
        if (p == null) {
            System.out.println("erreur plateau");
            return;
        }

        Jeu jeu = new Jeu(p);
        jeu.placementAleatoire();
        jeu.demarrer();
    }
}