import java.util.ArrayList;
import java.util.List;

public class SalleDeSport {

    private List<Adherent> adherents;
    private List<Seance> seances;

    public SalleDeSport() {
        adherents = new ArrayList<>();
        seances = new ArrayList<>();
    }

    public void ajouterAdherent(Adherent a) {
        adherents.add(a);
    }

    public void ajouterSeance(Seance s) {
        seances.add(s);
    }

    public List<Adherent> adherentsAvecSauna() {

        List<Adherent> result = new ArrayList<>();

        for (Adherent a : adherents) {
            if (a.getAbonnement().permetAccesSauna()) {
                result.add(a);
            }
        }

        return result;
    }

    public double chiffreAffairesPrestations() {

        double total = 0;

        for (Adherent a : adherents) {
            total += a.depensesTotales();
        }

        return total;
    }

    public Adherent trouverAdherent(int id) {

        for (Adherent a : adherents) {
            if (a.toString().contains("" + id)) {
                return a;
            }
        }

        throw new RuntimeException("Adhérent introuvable");
    }
}