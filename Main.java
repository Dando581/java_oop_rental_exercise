/*
Scanner sc = new Scanner(System.in);

boolean incorrect = false;

do {
    try {
    int x = sc.nextInt();
    incorrect = false;
    }

    catch (Exception e){
    System.out.println("Fehler!");
    incorrect = true;
    sc.next();
    }
}
while(incorrect);
*/

import java.util.Scanner;
import java.util.Arrays;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        Customer c1 = new Customer("Mr. Arthur Weasley", 1);
        Customer c2 = new Customer("Mrs. Hermine Granger", 2);
        Customer c3 = new Customer("Professor Albus Dumbledore", 3);
        Customer c4 = new Customer("Professor Remus Lupin", 4);
        Customer[] allCustomers = {c1, c2, c3, c4};

        Aircraft[] aircraftList = {
                Aircraft.createAircraft("Besen"),
                Aircraft.createAircraft("Ford Anglia"),
                Aircraft.createAircraft("Testral"),
                Aircraft.createAircraft("Flying Mofa")};

        Rental[] rentalList = new Rental[10];   //Platz für 10 Buchungen
        boolean programmRuns = true;

            while (programmRuns) {
                System.out.println("\nSei herzlich Willkommen bei ⭐Magic Aircrafts⭐!\n\nWir haben für jede Reise das passende Transportmittel!\n");
                System.out.println("Bitte triff eine Auswahl:\n \nEin Transportmittel buchen (1)\nAlle Buchungen anzeigen (2)\nEine Buchung stornieren (3)\nProgramm beenden (4)");

                int auswahl = sc.nextInt();

            switch (auswahl) {
                case 1:
                    System.out.println("Wer mietet? Bitte auswählen:\n\nArthur (1)\nHermine (2)\nAlbus (3)\nRemus (4)");
                    int index = sc.nextInt() - 1;

                    boolean found = false;
                    for (int i = 0; i < rentalList.length; i++) {
                        if (rentalList[i] == null) {
                            rentalList[i] = aircraftRent(aircraftList, allCustomers[index], i + 1);
                            System.out.println("\nDeine Buchung wurde erfolgreich gespeichert!\n");
                            found = true;
                            break;
                        }
                    }
                    if (!found)
                        System.out.println("Leider ist im Moment alles ausgebucht.");
                    break;

                case 2:
                    printBuchungsListe(rentalList);
                    break;

                case 3:
                    cancel(rentalList);
                    break;

                case 4:
                    System.out.println("\n🎇 Gute Reise und beehre uns recht bald wieder! 🛸");
                    programmRuns = false;
                    break;

                default:
                    System.out.println("Ungültige Eingabe! Bitte starte den Vorgang neu.");
            }
        }
    }

    public static Rental aircraftRent(Aircraft[] aircraftList, Customer c, int aktuelleNr) {
        System.out.println("\nFür wieviele Tage möchtest du dein magisches Transportmittel mieten?");
        int anz = sc.nextInt();
        System.out.println("\nWelches darf es denn sein? Bitte triff deine Wahl: \n\nBesen (1)\nFord Anglia (2)\nTestral (3)\nFlying Mofa (4)");
        int art = sc.nextInt();

        //try {
        Aircraft gewählt = null;
        switch (art) {
            case 1:
                System.out.println("Einfach, solide und vielfach unterschätzt - unsere einzigartigen Besen! 🧹");
                gewählt = Aircraft.createAircraft("Besen");
                ((Besen) gewählt).loopings();
                break;
            case 2:
                System.out.println("Du möchtest den berühmten Ford Anglia mieten? Eine hervorragende Wahl! 🚙");
                gewählt = Aircraft.createAircraft("Ford Anglia");
                break;
            case 3:
                System.out.println("Die Reise auf einem Testral ist eine wundervolle Erfahrung und bei Weitem nicht für alle geeignet!🪄\n");
                gewählt = Aircraft.createAircraft("Testral");
                ((Testral) gewählt).ortFinden();
                break;
            case 4:
                System.out.println("Du möchtest also wirklich das Fliegende Motorrad?! Respekt 😎");
                gewählt = Aircraft.createAircraft("Flying Mofa");
                ((FlyingMofa) gewählt).feuerAusloesen();
                break;
        }

        if (gewählt != null) {
            double preis = gewählt.calculateRentalCost(anz);
            System.out.println("Vielen Dank!\n\nDer Gesamtpreis für " + anz + " Tag(e) beträgt:\n" + preis + " Galleonen 💰");
            return new Rental(aktuelleNr, c, gewählt, anz);
        }
        return null;
    }

    public static void cancel(Rental[] rentalList) {
        System.out.println("\nWelche Buchungsnummer möchtest du stornieren?");
        int toCancel = sc.nextInt();
        boolean found = false;

        for (int i = 0; i < rentalList.length; i++) {
            if (rentalList[i] != null && rentalList[i].getRentalId() == toCancel) {
                rentalList[i] = null;
                System.out.println("Bunchungsnummer " + toCancel + " wurde erfolgreich storniert! 🌟");
                return;
            }
        }
                System.out.println("Fehler: Buchungsnummer nicht gefunden! Bitte versuche es erneut!");
    }

    public static void printBuchungsListe(Rental[] rentalList) {
        System.out.println("\n--- Die aktuellen Buchungen ---");
        for (Rental r : rentalList) {
            if (r != null) System.out.println(r);
        }
    }
}





