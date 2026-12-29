public class Main {
    public static void main(String[] args) {
        Lampe lampe = new Lampe();
        Ventilateur ventilateur = new Ventilateur();
        Telecommande telecommande = new Telecommande();

        // 1. Allumer la lampe
        telecommande.definirCommande(new AllumerLampe(lampe));
        telecommande.appuyerBouton();

        // 2. Éteindre la lampe
        telecommande.definirCommande(new EteindreLampe(lampe));
        telecommande.appuyerBouton();

        // 3. Allumer puis éteindre le ventilateur
        telecommande.definirCommande(new AllumerVentilateur(ventilateur));
        telecommande.appuyerBouton();

        telecommande.definirCommande(new EteindreVentilateur(ventilateur));
        telecommande.appuyerBouton();
    }
}