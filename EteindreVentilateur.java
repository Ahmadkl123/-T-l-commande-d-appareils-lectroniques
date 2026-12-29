public class EteindreVentilateur implements Commande {
    private Ventilateur ventilateur;

    public EteindreVentilateur(Ventilateur ventilateur) {
        this.ventilateur = ventilateur;
    }

    @Override
    public void executer() {
        ventilateur.eteindre();
    }
}