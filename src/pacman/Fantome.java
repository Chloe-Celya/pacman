package pacman;

public class Fantome extends Personnage {
    private String nom;
    private double gauche, droite, haut, bas;

    public Fantome(String nom, int l, int c, Plateau p, double gauche, double droite, double haut, double bas) {
        super(l, c, p);
        this.nom = nom;
        this.gauche = gauche;
        this.droite = droite;
        this.haut = haut;
        this.bas = bas;
    }

    public void deplacer(){
        System.out.println(nom + "se déplace");
    }

    public char getSymbole() {
        return nom.charAt(0); //indice 0 = 1ere lettre
    }


    public String getNom() {
        return nom;
    }

    public double getGauche() {
        return gauche;
    }

    public double getDroite() {
        return droite;
    }

    public double getHaut() {
        return haut;
    }

    public double getBas() {
        return bas;
    }

public void deplacementAleatoire() {
    double hasard = Math.random();
    int newl = this.l;
    int newc = this.c;
    
 
    if (hasard < gauche){ newc--; //idem que newc = newc - 1
        } else if (hasard < gauche + droite){ newc++; //idem que newc = newc + 1
        } else if (hasard < gauche + droite + haut){ newl--; //idem que newl = newl -1
        }else{ newl++; //idem que newl = newl + 1 
        }
    
    boolean pacmanPeutBouger = true;
    
    if (newl >= 0 && newl < p.getHauteur() && 
        newc >= 0 && newc < p.getLargeur() &&
        p.getCase(newl, newc) != ElementGrille.MUR) 
    
    if (pacmanPeutBouger){
        this.l = newl;
        this.c = newc;
    }
}
}