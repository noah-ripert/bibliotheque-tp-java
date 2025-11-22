public abstract class Document {
    // Les attributs (variables de la classe)
    private String id;
    private String titre;
    private String auteur;
    private int anneePublication;
    private boolean estEmprunte;

    // Le constructeur (pour créer un document)
    public Document(String id, String titre, String auteur, int anneePublication) {
        this.id = id;
        this.titre = titre;
        this.auteur = auteur;
        this.anneePublication = anneePublication;
        this.estEmprunte = false; // Au début, pas emprunté
    }

    // Les getters (pour lire les valeurs)
    public String getId() {
        return id;
    }

    public String getTitre() {
        return titre;
    }

    public String getAuteur() {
        return auteur;
    }

    public boolean estEmprunte() {
        return estEmprunte;
    }

    // Les setters (pour modifier les valeurs)
    public void setEstEmprunte(boolean estEmprunte) {
        this.estEmprunte = estEmprunte;
    }

    // Méthode abstraite (chaque type de document calculera différemment)
    public abstract double calculerFraisRetard(int joursRetard);

    // Pour afficher les infos
    public String toString() {
        return "ID: " + id + ", Titre: " + titre + ", Auteur: " + auteur;
    }
}