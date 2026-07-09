package views;

import entity.Vehicule;
import services.VehiculeService;
import java.util.Scanner;
import java.util.List;

public class MainView {

    public static void main(String[] args) {

        VehiculeService service = new VehiculeService();
        Scanner sc = new Scanner(System.in);
        int choix = 0;

        while (choix != 5) {
            System.out.println("\nQue souhaitez-vous faire ?");
            System.out.println("1. Ajouter un véhicule");
            System.out.println("2. Afficher tous les véhicules de la flotte");
            System.out.println("3. Afficher le(s) véhicule  avec le moins de kilomètres");
            System.out.println("4. Afficher le tarif moyen de location journalier");
            System.out.println("5. Quitter");

            choix = sc.nextInt();
            sc.nextLine();

            if (choix == 1) {
                System.out.print("Marque : ");
                String marque = sc.nextLine();
                System.out.print("Modèle : ");
                String modele = sc.nextLine();
                System.out.print("Kilométrage : ");
                int km = sc.nextInt();
                System.out.print("Tarif journalier : ");
                double tarif = sc.nextDouble();

                service.ajouterVehicule(marque, modele, km, tarif);
                System.out.println("Véhicule ajouté ");

            } else if (choix == 2) {
                List<Vehicule> liste = service.getFlotte();
                if (liste.isEmpty()) {
                    System.out.println("Le parc automobile est actuellement vide.");
                } else {
                    for (Vehicule v : liste) {
                        System.out.println(v.toString());
                    }
                }
            } else if (choix == 3) {
                List<Vehicule> listeMoinsKm = service.getVehiculesMoinsKilometres();
                if (listeMoinsKm.isEmpty()) {
                    System.out.println("Le parc automobile est actuellement vide.");
                } else {
                    System.out.println("Véhicule(s) avec le moins de kilomètres :");
                    for (Vehicule v : listeMoinsKm) {
                        System.out.println(v.toString());
                    }
                }
            } else if (choix == 4) {
                double moyenne = service.getTarifMoyen();
                System.out.println("Tarif moyen : " + moyenne + "par jour");
            }
        }
        System.out.println("Au revoir");
        sc.close();
    }
}