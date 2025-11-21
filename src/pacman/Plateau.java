package pacman;

//l = ligne, pas confondre avc largeur, c = colonne
// code pour le plateau du jeu
public class Plateau { // uniquement hauteur et largeur car les cases sont des carrés donc 2D
    private ElementGrille[][] grille;
    private int h;
    private int larg; //larg = largeur et l = ligne

    private Plateau(int h, int larg) { //<- constructeur privé
        this.h = h;
        this.larg = larg;
        this.grille = new ElementGrille[h][larg];
    }

//consigne pleateau chaîne de caractères
    public static Plateau aPartirDeTexte(String txt) {
        int larg = 0;
        
        while (larg * larg < txt.length()){
            larg++;
        }
        if (larg * larg != txt.length()) {
            System.err.println("La grille n'est pas carré");
            return null;
        }

        int h = larg;

        Plateau p = new Plateau (h, larg); //<-création du tableau + suppression longueur?

        for (int i = 0; i < txt.length(); i++) { //i = index
           int l = i / larg;
           int c = i % larg;

           if (txt.charAt(i) == 'X') {
               p.grille[l][c] = ElementGrille.MUR;
           } else {
               p.grille[l][c] = ElementGrille.NOURRITURE;
           }
        }
        
        return p;
    }

    //partie pour l'affichage du plateau
    public void afficher() {
        for (int l = 0; l < h; l++) {
            for (int c = 0; c < larg; c++) {
                char symbole = (grille[l][c] == ElementGrille.MUR) ? 'X' : ' '; //J'ai eu énormément de mal avec ces lignes!
                System.out.print(symbole);
            }
            System.out.println();
        }
    }

    public void afficherAvecPersonnages(PacMan pacman, Fantome[] fantomes) {
    for (int l = 0; l < h; l++) {
        for (int c = 0; c < l; c++) {
            
            char symbole = ' ';
            
            if (pacman.getLigne() == l && pacman.getColonne() == c) {
                symbole = pacman.getSymbole();
            }
            else {
                for (Fantome fantome : fantomes) {
                    if (fantome.getLigne() == l && fantome.getColonne() == c) {
                        symbole = fantome.getSymbole();
                        break;
                    }
                }
            }
            
            // La case doit pouvoir s'afficher s'il n'y a pas de personnage
            if (symbole == ' ') {
                if (grille[l][c] == ElementGrille.MUR) {
                    symbole = 'X';
                } else if (grille[l][c] == ElementGrille.NOURRITURE) {
                    symbole = '*';
                }
            }
            
            System.out.print(symbole);
        }
        System.out.println();
    }
}
                

    public int getLargeur() {
        return larg;
    }

    public int getHauteur() {
        return h;
    }

    public ElementGrille getCase(int l, int c) {
        return grille[l][c];
    }

    public void setCase(int l, int c, ElementGrille elem) {
        grille[l][c] = elem;
    }

}

