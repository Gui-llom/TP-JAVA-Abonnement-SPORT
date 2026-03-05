import java.time.LocalDate;

public class AbonnementBasic extends Abonnement {

    public AbonnementBasic(String ref, LocalDate dateDebut, int dureeMois, double prixMensuel) {
        super(ref, dateDebut, dureeMois, prixMensuel);
    }

    @Override
    public boolean permetAccesSauna() {
        return false;
    }

    @Override
    public int creditsCoachInclus() {
        return 0;
    }
}