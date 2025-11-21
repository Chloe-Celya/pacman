package pacman;

public abstract class Personnage {
    protected int l, c; //rpl: l = ligne et c = colonne
    protected Plateau p;

    public Personnage(int l, int c, Plateau p){
        this.l = l;
        this.c = c;
        this.p = p;
    }

    public abstract void deplacer();
    public int getLigne() {
        return l;
    }

    public int getColonne() {
        return c;
    }

    public Plateau getPlateau() {
        return p;
    }

    public void setLigne(int l) {
        this.l = l;
    }

    public void setColonne(int c) {
        this.c = c;
    }

}