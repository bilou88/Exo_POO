import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        CoffeeMachine machine = new CoffeeMachine();

        Product espresso = new Product("Café Court (Espresso)", 1.50, 10, 10, 1);
        Product longCoffee = new Product("Café Long (Allongé)", 2.00, 20, 10, 1);

        while (true) {
            System.out.println("\n==== MACHINE À CAFÉ - GARE DE MONTPELLIER ===");
            System.out.println("\n--                                         --");
            System.out.println("\n--                                         --");
            System.out.println("\n--       BIEVENUE NOUS VOUS LAISSONS       --");
            System.out.println("\n--    CHOISIR CE QUI VOUS FAIREZ PLAISIR   --");
            System.out.println("\n--                                         --");
            System.out.println("\n--                                         --");
            System.out.println("\n--     POUR TOUT PROBLEME 0473627398       --");
            System.out.println("\n=============================================");
            System.out.println(machine.status());

            System.out.println("\n1) Acheter Café Court (1.50 €)");
            System.out.println("2) Acheter Café Long  (2.00 €)");
            System.out.println("3) Insérer de la monnaie");
            System.out.println("4) MENU TECHNICIEN (Accès restreint)");
            System.out.println("0) Quitter");
            System.out.print("Votre choix : ");

            String choice = sc.nextLine().trim();

            if (choice.equals("0")) {
                System.out.println("Au revoir.");
                sc.close();
                return;

            } else if (choice.equals("1")) {
                System.out.println(sucreMenu(sc));
                System.out.println(machine.order(espresso));

            } else if (choice.equals("2")) {
                System.out.println(sucreMenu(sc));
                System.out.println(machine.order(longCoffee));

            } else if (choice.equals("3")) {
                System.out.print("Montant à insérer (€) : ");
                String s = sc.nextLine().trim().replace(',', '.');
                try {
                    double amount = Double.parseDouble(s);
                    System.out.println(machine.insertMoney(amount));
                } catch (NumberFormatException e) {
                    System.out.println("Entrée invalide.");
                }

            } else if (choice.equals("4")) {
                technicianMenu(sc, machine);

            } else {
                System.out.println("Choix invalide.");
            }
        }
    }

    private static String sucreMenu(Scanner sc) {
        System.out.println("\n--- SUCRE ---");
        System.out.println("0) Sans sucre");
        System.out.println("1) 1 sucre");
        System.out.println("2) 2 sucres");
        System.out.print("Votre choix : ");

        String s = sc.nextLine().trim();

        int nb;
        try {
            nb = Integer.parseInt(s);
        } catch (NumberFormatException e) {
            nb = 0;
        }

        if (nb < 0 || nb > 2) nb = 0;

        return "Sucre sélectionné : " + nb;
    }

    private static void technicianMenu(Scanner sc, CoffeeMachine machine) {
        System.out.println("\n--- MENU TECHNICIEN ---");
        System.out.println("1) Recharger (eau, grains, gobelets)");
        System.out.println("2) Détartrer (débloquer la machine)");
        System.out.println("3) Récupérer l'argent (vider la caisse)");
        System.out.println("0) Retour");
        System.out.print("Choix technicien : ");

        String c = sc.nextLine().trim();

        if (c.equals("1")) {
            System.out.println(machine.refill());
        } else if (c.equals("2")) {
            System.out.println(machine.descale());
        } else if (c.equals("3")) {
            System.out.println(machine.collectMoney());
        } else if (!c.equals("0")) {
            System.out.println("Choix invalide.");
        }
    }
}
