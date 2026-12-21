package ma.est.hotelservices.modele;

/** Une chambre identifiée par son numéro et sa capacité. */
public class Chambre {
    private final String numero;
    private final int capacite;

    /** Crée une chambre avec son numéro et sa capacité. */
    public Chambre(String numero, int capacite) {
        this.numero = numero;
        this.capacite = capacite;
    }

    /** Retourne le numéro de la chambre. */
    public String getNumero() {
        return numero;
    }

    /** Retourne la capacité maximale. */
    public int getCapacite() {
        return capacite;
    }
}
