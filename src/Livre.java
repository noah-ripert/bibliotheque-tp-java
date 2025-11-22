public class Livre extends Document {
    // Attributs spécifiques au livre
    private String isbn;
    private int nombrePages;

    // Constructeur
    public Livre(String id, String titre, String auteur, int anneePublication,
                 String isbn, int nombrePages) {
        super(id, titre, auteur, anneePublication); // Appelle le constructeur de Document
        this.isbn = isbn;
        this.nombrePages = nombrePages;
    }

    // Getters
    public String getIsbn() {
        return isbn;
    }

    public int getNombrePages() {
        return nombrePages;
    }

    // On doit obligatoirement implémenter la méthode abstraite
    @Override
    public double calculerFraisRetard(int joursRetard) {
        return joursRetard * 0.50; // 0.50€ par jour
    }

    @Override
    public String toString() {
        return "LIVRE - " + super.toString() + ", ISBN: " + isbn;
    }
}