package pacman;

// ATTENTION Nourriture = Gomme, je l'ai changé pour confort

import java.util.Random; // pour cette contrainte de l'aléatoire
import java.util.Scanner;

public class Jeu {
    private Plateau p;
    private PacMan pacman;
    private Fantome[] fantomes;
    private Random random;

    public Jeu(Plateau p) {
        this.p = p;
        this.fantomes = new Fantome[4];  // 4 fantômes : I J L M
        this.random = new Random();
    }

    public void placerPacMan(int l, int c) {
        this.pacman = new PacMan(l, c, p);
    }

    public void placerFantome(int i, String nom, int l, int c, double gauche, double droite, double haut, double bas) {
        fantomes[i] = new Fantome(nom, l, c, p, gauche, droite, haut, bas);
    }

    public void afficher() {
        p.afficherAvecPersonnages(pacman, fantomes);
    }

    public void placementAleatoire(){
        int[] positionPacman = CaseVide();
        this.pacman = new PacMan(positionPacman[0], positionPacman[1], p);
        String[] noms = {"I", "J", "L", "M"};
        for (int i = 0; i < 4; i++) {
            int[] position = CaseVide();
            fantomes[i] = new Fantome(noms[i], position[0], position[1], p, 0.25, 0.25, 0.25, 0.25);
        }
    }

    private int[] CaseVide(){
        int l, c;
    while (true) {
        l = random.nextInt(p.getHauteur());
        c = random.nextInt(p.getLargeur());
        
        if (p.getCase(l, c) == ElementGrille.MUR) {continue;}
        
        boolean dispo = true;
        if (pacman != null && pacman.getLigne() == l && pacman.getColonne() == c) {
            dispo = false;
        }
        
        for (int i = 0; i < fantomes.length; i++) {
            if (fantomes[i] != null) {
                if (fantomes[i].getLigne() == l && fantomes[i].getColonne() == c) {
                    dispo = false;
                }
            }
        }
        if (dispo) {
            break;
        }
    }
    
    int[] resultat = new int[4];
    resultat[0] = l;
    resultat[1] = c;
    return resultat;
    }


public boolean deplacerPacMan(char direction) {
    int newl = pacman.getLigne();
    int newc = pacman.getColonne();

    if (direction == 'z') { newl--;  //z = en haut, c'est la même chose que nexl = newl - 1
        }else if (direction == 's'){ newl++; //s = en bas, idem que newl = newl + 1
        }else if (direction == 'q'){ newc--;   //q = à gauche, idem que newc = newc - 1
        }else if (direction == 'd'){ newc++;   //d = à droite, idem newc = newc + 1
        }else {
            System.out.println("mauvaise direction!");
            return false;
        }

    if (newl < 0 || newl >= p.getHauteur()){
        System.out.println("tu sors du jeu");
        return false;
    }
    if (newc < 0 || newc >= p.getLargeur()){
        System.out.println("tu sors du jeu");
        return false;
    }
    if (p.getCase(newl, newc) == ElementGrille.MUR){
        System.out.println("présence d'un mur");
        return false;
    }

    // Cette partie concerne le déplacement de Pac-Man sur le plateau
    pacman.setLigne(newl);
    pacman.setColonne(newc);

    // Si food alors PacMan peut manger
    if (p.getCase(newl, newc) == ElementGrille.NOURRITURE) {
        p.setCase(newl, newc, ElementGrille.VIDE);
    }

    return true;
}
// Si Pac-Man touche un fantôme
public boolean pacmanMangeFantome() {
    for (Fantome fantome : fantomes) {
        if (fantome.getLigne() == pacman.getLigne() && fantome.getColonne() == pacman.getColonne()) {
            return true;
        }
    }
    return false;
}

// Compter la nourriture restante en cas d'absence de collision, c'est la 2nde méthode pour finir la partie
public int compterNourriture() {
    int nb = 0;
    for (int l = 0; l < p.getHauteur(); l++) {
        for (int c = 0; c < p.getLargeur(); c++) {
            if (p.getCase(l, c) == ElementGrille.NOURRITURE) {
                nb++;
            }
        }
    }
    return nb;
}

// Cette partie consiste à démarrer le jeu
public void demarrer() {
    Scanner scanner = new Scanner(System.in);
    System.out.println("PACMAN");
    System.out.println("z=haut, q=gauche, s=bas, d=droite, a=quitter\n");
    System.out.println("");

    boolean continuer = true;

    while (true) {
        afficher();
        int reste = compterNourriture();
        System.out.println("Nourriture" + reste);
        
        if (reste == 0) {
            System.out.println("Super, tu as gagné!");
            continuer = false; //partie gagnante donc pas nécessaire de poursuivre la partie
            break;
        }
        
        System.out.print("Mouvement");
        String input = scanner.nextLine();
        if (input.isEmpty()) {
            continue;
        }
        
        char direction = input.charAt(0);
        if (direction == 'x') {
            System.out.println("Partie abandonnée - Dommage");
            continuer = false;
            break;
        }
        
        if (!deplacerPacMan(direction)){ continue;
        }
        

        if (pacmanMangeFantome()) { //cette collision est uniquement si le joueur a dirigé son PacMan vers un fantôme donc défaite
            afficher();
            System.out.println("\n Vous avez perdu mouahahahah !");
            continuer = false;
            break;
        }
        
        for (Fantome fantome : fantomes) {
            fantome.deplacementAleatoire();
        }
        
        if (pacmanMangeFantome()) { //cette collision est uniquqment si un fantôe s'est dirigé vers le PacMan donc 2e cas de défaite
            afficher();
            System.out.println("\n vous avez perdu mouahahahah !");
            break;
        }
    }
    
    scanner.close();
}
}
