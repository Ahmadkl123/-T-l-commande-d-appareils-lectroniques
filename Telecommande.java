public class Telecommande {
    private Commande commande;

    public void definirCommande(Commande c) {
        this.commande = c;
    }

    public void appuyerBouton() {
        if (commande != null) {
            commande.executer();
        } else {
            System.out.println("Aucune commande n'est assignée à ce bouton.");
        }
    }
}