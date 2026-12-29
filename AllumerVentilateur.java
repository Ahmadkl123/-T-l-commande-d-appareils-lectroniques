public class AllumerVentilateur implements Commande {
    private Ventilateur ventilateur;

    public AllumerVentilateur(Ventilateur ventilateur) {
        this.ventilateur = ventilateur;
    }

    @Override
    public void executer() {
        ventilateur.allumer();
    }
}