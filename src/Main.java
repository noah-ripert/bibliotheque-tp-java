public class Main {
    public static void main(String[] args) {
        // Créer un livre
        Livre livre1 = new Livre("L001", "Le Seigneur des Anneaux",
                "J.R.R. Tolkien", 1954,
                "978-2-07-061332-8", 1200);

        // Afficher les infos
        System.out.println(livre1);

        // Calculer des frais de retard
        double frais = livre1.calculerFraisRetard(5); // 5 jours de retard
        System.out.println("Frais pour 5 jours de retard : " + frais + "€");

        // Emprunter le livre
        livre1.setEstEmprunte(true);
        System.out.println("Le livre est emprunté ? " + livre1.estEmprunte());
    }
}