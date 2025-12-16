public class Product {
   
    private String name;
    private double price;
    private int waterCl;
    private int beansG;
    private int cups;
    private int coffeSugar;


    
    public Product(String name, double price, int waterCl, int beansG, int cups) {
        this.name = name;
        this.price = price;
        this.waterCl = waterCl;
        this.beansG = beansG;
        this.cups = cups;
        this.coffeSugar = coffeSugar;
    }


    public String getName() { return this.name; }
    public double getPrice() { return this.price; }
    public int getWaterCl() { return this.waterCl; }
    public int getBeansG() { return this.beansG; }
    public int getCups() { return this.cups; }
    public int getCoffeSugar() { return this.coffeSugar; }
     }


