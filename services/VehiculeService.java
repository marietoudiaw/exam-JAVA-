package services;

import entity.Vehicule;
import java.util.ArrayList;
import java.util.List;

public class VehiculeService {
    private List<Vehicule> flotte = new ArrayList<>();

    public void ajouterVehicule(String marque, String modele, int km, double tarif) {
        if (km >= 0 && tarif > 0) {
            Vehicule v = new Vehicule(marque, modele, km, tarif);
            flotte.add(v);
        }
    }

    public List<Vehicule> getVehiculesMoinsKilometres() {
        List<Vehicule> resultat = new ArrayList<>();
        if (flotte.isEmpty())
            return resultat;

        int min = flotte.get(0).getKilometrage();
        for (Vehicule v : flotte) {
            if (v.getKilometrage() < min)
                min = v.getKilometrage();
        }

        for (Vehicule v : flotte) {
            if (v.getKilometrage() == min)
                resultat.add(v);
        }
        return resultat;
    }

    public List<Vehicule> getFlotte() {
        return flotte;
    }

    public double getTarifMoyen() {
        if (flotte.isEmpty()) {
            return 0;
        }
        double total = 0;
        for (Vehicule v : flotte) {
            total = total + v.getTarifJournalier();
        }
        return total / flotte.size();
    }
}
