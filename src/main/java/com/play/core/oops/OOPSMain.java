package com.play.core.oops;

public class OOPSMain {
    public static void main(String[] args) {
        TechStock stock = new TechStock();
        Stock stock2 = new TechStock();
        stock.getPrice();
        stock2.getPrice();
        stock.techFocus();

        Bank bank = new Bank();
        WholesaleBank wholesaleBank = new WholesaleBank();
        Bank wholesaleBank1 = new WholesaleBank();
        wholesaleBank.printName();
        wholesaleBank.speciality();
        bank.printName();

        wholesaleBank1.printName();


    }
}
