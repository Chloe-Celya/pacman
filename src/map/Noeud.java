package map;

public class Noeud<K extends Comparable<K>, V> {
    K cle;
    V val;    //valeur
    Noeud<K, V> g;  //gauche
    Noeud<K, V> d;  //droit

    public Noeud(K cle, V v) {
        this.cle = cle;
        this.val = val;
        this.g = null;
        this.d = null;
    }

    //Q°6
    public V ajoute(K cle, V val) {
        V ancienne = null;
        
        if (cle.compareTo(this.cle) == 0) {
            ancienne = this.val;
            this.val = val;
            return ancienne;
        }
        
        if (cle.compareTo(this.cle) < 0) {
            if (this.g == null) {
                this.g = new Noeud<>(cle, val);
            } else {
                ancienne = this.g.ajoute(cle, val);
            }
        } else {
            if (this.d == null) {
                this.d = new Noeud<>(cle, val);
            } else {
                ancienne = this.d.ajoute(cle, val);
            }
        }
        
        return ancienne;
    }

    //Q°4
    public V get(K cle) {
        if (cle.compareTo(this.cle) == 0) {
            return this.val;
        }
        
        if (cle.compareTo(this.cle) < 0) {
            if (this.g == null) {
                return null;
            }
            return this.g.get(cle);
        } else {
            if (this.d == null) {
                return null;
            }
            return this.d.get(cle);
        }
    }

    //Q°1
    public boolean contientCle(K cle) {
        if (cle.compareTo(this.cle) == 0) {
            return true;
        }
        
        if (cle.compareTo(this.cle) < 0) {
            if (this.g == null) return false;
            return this.g.contientCle(cle);
        } else {
            if (this.d == null) return false;
            return this.d.contientCle(cle);
        }
    }

    //Q°2
    public boolean containsValue(V val) {
        if (this.val.equals(val)) {
            return true;
        }
        
        boolean trouve = false;
        if (this.g != null) {
            trouve = this.g.containsValue(val);
        }
        if (!trouve && this.d != null) {
            trouve = this.d.containsValue(val);
        }
        
        return trouve;
    }

    //Q°8
    public int size() {
        int nb = 1;
        
        if (this.g != null) {
            nb = nb + this.g.size();
        }
        if (this.d != null) {
            nb = nb + this.d.size();
        }
        
        return nb;
    }

    //Q°9
    public void ajouteValues(java.util.ArrayList<V> liste) {
        liste.add(this.val);
        
        if (this.g != null) {
            this.g.ajouteValues(liste);
        }
    
        if (this.d != null) {
            this.d.ajouteValues(liste);
        }
    }
}