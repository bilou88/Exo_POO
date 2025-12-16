import java.util.Locale;
import java.util.Scanner; 


public class CoffeeMachine {

    public static final int MAX_WATER = 100;
    public static final int MAX_BEANS = 50;
    public static final int MAX_CUPS  = 10;
    public static final int LIMIT_COFFEES = 5;
    public static final int MAX_COFFEE_SUGAR = 10;



    private int water;
    private int beans;
    private int cups;
    private int coffeesServed;
    private int coffeeSugar;

    private double credit;   
    private double cashbox;

    
    public CoffeeMachine() {
        this.water = MAX_WATER;
        this.beans = MAX_BEANS;
        this.cups  = MAX_CUPS;
        this.coffeesServed = 0;
        this.credit = 0.0;
        this.cashbox = 0.0;
        this.coffeeSugar = coffeeSugar;
    }


    public int getWater() { return this.water; }
    public int getBeans() { return this.beans; }
    public int getCups() { return this.cups; }
    public int getCoffeesServed() { return this.coffeesServed; }
    public double getCredit() { return this.credit; }
    public double getCashbox() { return this.cashbox; }
    public int getCoffeeSugar() { return this.coffeeSugar; }


    public void setCredit(double credit) {
        if (credit >= 0) this.credit = credit;
    }

    public boolean isScaled() {
        return this.coffeesServed >= LIMIT_COFFEES;
    }

    public String status() {
        return String.format(Locale.US,
                "Stocks -> Eau: %d/%d cl | Grains: %d/%d g | Gobelets: %d/%d%n" +
                "Usure -> Cafés servis: %d/%d | Crédit: %.2f € | Caisse: %.2f €",
                water, MAX_WATER, beans, MAX_BEANS, cups, MAX_CUPS,
                coffeesServed, LIMIT_COFFEES, credit, cashbox);
    }

    public String insertMoney(double amount) {
        if (amount <= 0) return "Montant invalide.";
        this.credit += amount;
        return String.format(Locale.US, "Crédit ajouté. Crédit actuel : %.2f €", this.credit);
    }

    public void setCoffeeSugar(int coffeeSugar) {
        if (coffeeSugar >= 0) this.coffeeSugar = coffeeSugar;
    }

    public String order(Product p) {
       
        if (isScaled()) return "ERREUR : Machine entartrée - Appelez le technicien";

     
        if (this.credit + 1e-9 < p.getPrice()) {
            double missing = p.getPrice() - this.credit;
            return String.format(Locale.US,
                    "Crédit insuffisant, ajoutez de la monnaie (manque %.2f €).", missing);
        }

   
        if (this.water < p.getWaterCl()) return "Erreur : Plus assez d'eau !";
        if (this.beans < p.getBeansG()) return "Erreur : Plus assez de grains de café !";
        if (this.cups < p.getCups()) return "Erreur : Plus de gobelets !";

  
        this.water -= p.getWaterCl();
        this.beans -= p.getBeansG();
        this.cups  -= p.getCups();

        this.credit -= p.getPrice();
        this.cashbox += p.getPrice();
        this.coffeesServed++;

        return "Votre café est prêt ! (" + p.getName() + ")";
    }

    
    public String refill() {
        this.water = MAX_WATER;
        this.beans = MAX_BEANS;
        this.cups  = MAX_CUPS;
        this.coffeeSugar = MAX_COFFEE_SUGAR;
        return "Rechargement effectué (eau, grains, sucre, gobelets au maximum).";
    }

    public String descale() {
        this.coffeesServed = 0;
        return "Détartrage effectué (compteur de cafés remis à 0).";
    }

    public String collectMoney() {
        double amount = this.cashbox;
        this.cashbox = 0.0;
        return String.format(Locale.US,
                "Récupération effectuée : %.2f € (caisse remise à 0).", amount);
    }
}

