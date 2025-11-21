package pacman;

public class PacMan extends Personnage {
    public PacMan(int l, int c, Plateau p){
        super(l, c, p);
    }

    public void deplacer(){
    }
    public char getSymbole(){
        return 'C';
    }
}
