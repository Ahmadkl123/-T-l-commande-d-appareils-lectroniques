public class AllumerLampe implements Commande {
    private Lampe lampe;

    public AllumerLampe(Lampe lampe) {
        this.lampe = lampe;
    }

    @Override
    public void executer() {
        lampe.allumer();
    }
}