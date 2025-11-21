package map;

import java.util.ArrayList;

public class TP2Map<K extends Comparable<K>, V> {
    private Noeud<K, V> racine;

    public TP2Map() {
        this.racine = null;
    }

    //Q°6
    public V put(K cle, V val) {
        if (this.racine == null) {
            this.racine = new Noeud<>(cle, val);
            return null;
        } else {
            return this.racine.ajoute(cle, val);
        }
    }

    public void ajoute(K cle, V val) {
        if (this.racine == null) {
            this.racine = new Noeud<>(cle, val);
        } else {
            this.racine.ajoute(cle, val);
        }
    }

    public void clear() {
        this.racine = null;
    }

    //Q°1
    public boolean containsKey(K cle) {
        if (this.racine == null) {
            return false;
        }
        return this.racine.contientCle(cle);
    }

    //Q°2
    public boolean containsValue(V val) {
        if (this.racine == null) {
            return false;
        }
        return this.racine.containsValue(val);
    }

    //Q°3
    public V getOrDefault(K cle, V defaultValue) {
        V resultat = this.get(cle);
        if (resultat == null) {
            return defaultValue;
        }
        return resultat;
    }

    //Q°4
    public V get(K cle) {
        if (this.racine == null) {
            return null;
        }
        return this.racine.get(cle);
    }

    //Q°5
    public boolean isEmpty() {
        return this.racine == null;
    }

    //Q°7
    public V remplace(K cle, V val) {
        if (!this.containsKey(cle)) {
            return null;
        }
        
        return this.racine.ajoute(cle, val);
    }

    //Q°8
    public int size() {
        if (this.racine == null) {
            return 0;
        }
        return this.racine.size();
    }

    //Q°9
    public ArrayList<V> values() {
        ArrayList<V> liste = new ArrayList<>();
        
        if (this.racine != null) {
            this.racine.ajouteValues(liste);
        }
        
        return liste;
    }

    //Q°10
    //Je n'ai pas réussi, ni compris car je rencontre constamment une erreur lorrs de la compilation
}