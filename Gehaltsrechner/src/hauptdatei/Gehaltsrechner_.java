package hauptdatei;


		import java.util.Scanner;

		/**
		 * Hauptklasse für den Brutto-Netto-Gehaltsrechner
		 * 
		 * Diese Anwendung berechnet das Nettogehalt basierend auf dem Bruttogehalt
		 * unter Berücksichtigung von Sozialversicherung, Lohnsteuer und Kirchensteuer
		 */
		public class Gehaltsrechner {
		    
		    // Lohnsteuersätze nach Steuerklasse (vereinfacht, pauschal)
		    private static final double LOHNSTEUER_KLASSE_I = 20.0;
		    private static final double LOHNSTEUER_KLASSE_II = 20.0;  // Wie Klasse I
		    private static final double LOHNSTEUER_KLASSE_III = 15.0;
		    private static final double LOHNSTEUER_KLASSE_IV = 18.0;
		    
		    private Scanner scanner;
		    
		    public Gehaltsrechner() {
		        this.scanner = new Scanner(System.in);
		    }
		    
		    /**
		     * Hauptmethode - Einstiegspunkt der Anwendung
		     */
		    public static void main(String[] args) {
		        Gehaltsrechner rechner = new Gehaltsrechner();
		        rechner.starten();
		    }
		    
		    /**
		     * Startet die Gehaltsberechnung und koordiniert die Eingabe/Ausgabe
		     */
		    public void starten() {
		        System.out.println("==============================================");
		        System.out.println("   BRUTTO-NETTO-GEHALTSRECHNER");
		        System.out.println("==============================================\n");
		        
		        // Eingabe der Daten
		        double bruttogehalt = eingabeBruttogehalt();
		        int steuerklasse = eingabeSteuerklasse();
		        double kirchensteuersatz = eingabeKirchensteuer();
		        double zusatzbeitrag = eingabeZusatzbeitrag();
		        boolean kinderlos = eingabeKinderlos();
		        
		        // Berechnung durchführen
		        berechneUndAusgeben(bruttogehalt, steuerklasse, kirchensteuersatz, 
		                           zusatzbeitrag, kinderlos);
		        
		        scanner.close();
		    }
		    
		    /**
		     * Eingabe des monatlichen Bruttogehalts mit Validierung
		     * 
		     * @return Bruttogehalt in Euro
		     */
		    private double eingabeBruttogehalt() {
		        double brutto = -1;
		        while (brutto < 0) {
		            System.out.print("Bruttogehalt (monatlich) in Euro: ");
		            try {
		                brutto = Double.parseDouble(scanner.nextLine());
		                if (brutto < 0) {
		                    System.out.println("Fehler: Bruttogehalt darf nicht negativ sein!");
		                }
		            } catch (NumberFormatException e) {
		                System.out.println("Fehler: Bitte geben Sie eine gültige Zahl ein!");
		            }
		        }
		        return brutto;
		    }
		    
		    /**
		     * Eingabe der Steuerklasse mit Validierung
		     * 
		     * @return Steuerklasse (I-IV als 1-4)
		     */
		    private int eingabeSteuerklasse() {
		        int klasse = -1;
		        while (klasse < 1 || klasse > 4) {
		            System.out.print("Steuerklasse (I-IV bzw. 1-4): ");
		            try {
		                klasse = Integer.parseInt(scanner.nextLine());
		                if (klasse < 1 || klasse > 4) {
		                    System.out.println("Fehler: Steuerklasse muss zwischen I und IV liegen!");
		                }
		            } catch (NumberFormatException e) {
		                System.out.println("Fehler: Bitte geben Sie eine gültige Zahl (1-4) ein!");
		            }
		        }
		        return klasse;
		    }
		    
		    /**
		     * Eingabe der Kirchensteuer basierend auf Bundesland
		     * 
		     * @return Kirchensteuersatz in Prozent (0, 8 oder 9)
		     */
		    private double eingabeKirchensteuer() {
		        System.out.println("\nKirchensteuer nach Bundesland:");
		        System.out.println("  0 = Nicht konfessionell / keine Kirchensteuer");
		        System.out.println("  8 = Baden-Württemberg oder Bayern (8%)");
		        System.out.println("  9 = Alle anderen Bundesländer (9%)");
		        
		        double satz = -1;
		        while (satz != 0 && satz != 8 && satz != 9) {
		            System.out.print("Kirchensteuersatz (0, 8 oder 9): ");
		            try {
		                satz = Double.parseDouble(scanner.nextLine());
		                if (satz != 0 && satz != 8 && satz != 9) {
		                    System.out.println("Fehler: Bitte 0, 8 oder 9 eingeben!");
		                }
		            } catch (NumberFormatException e) {
		                System.out.println("Fehler: Bitte eine gültige Zahl eingeben!");
		            }
		        }
		        return satz;
		    }
		    
		    /**
		     * Eingabe des Krankenkassenzusatzbeitrags
		     * 
		     * @return Zusatzbeitrag in Prozent
		     */
		    private double eingabeZusatzbeitrag() {
		        System.out.print("\nKrankenkassenzusatzbeitrag in % (Standard 1,3): ");
		        String eingabe = scanner.nextLine().trim();
		        
		        if (eingabe.isEmpty()) {
		            return 1.3; // Standardwert
		        }
		        
		        try {
		            double zusatz = Double.parseDouble(eingabe.replace(',', '.'));
		            if (zusatz < 0) {
		                System.out.println("Warnung: Negativer Wert wird auf 0 gesetzt");
		                return 0;
		            }
		            return zusatz;
		        } catch (NumberFormatException e) {
		            System.out.println("Ungültige Eingabe - verwende Standard 1,3%");
		            return 1.3;
		        }
		    }
		    
		    /**
		     * Eingabe ob Person kinderlos und über 23 Jahre
		     * 
		     * @return true wenn kinderlos über 23
		     */
		    private boolean eingabeKinderlos() {
		        System.out.print("Kinderlos und über 23 Jahre? (j/n): ");
		        String eingabe = scanner.nextLine().trim().toLowerCase();
		        return eingabe.equals("j") || eingabe.equals("ja");
		    }
		    
		    /**
		     * Führt die komplette Berechnung durch und gibt das Ergebnis aus
		     */
		    private void berechneUndAusgeben(double bruttogehalt, int steuerklasse, 
		                                     double kirchensteuersatz, double zusatzbeitrag, 
		                                     boolean kinderlos) {
		        
		        // Abgabenberechner instanziieren
		        Abgabenberechner abgaben = new Abgabenberechner(zusatzbeitrag, kinderlos);
		        
		        // Sozialversicherung berechnen
		        double krankenversicherung = abgaben.berechneKrankenversicherung(bruttogehalt);
		        double rentenversicherung = abgaben.berechneRentenversicherung(bruttogehalt);
		        double arbeitslosenversicherung = abgaben.berechneArbeitslosenversicherung(bruttogehalt);
		        double pflegeversicherung = abgaben.berechnePflegeversicherung(bruttogehalt);
		        double gesamtSV = abgaben.berechneGesamtSozialversicherung(bruttogehalt);
		        
		        // Lohnsteuer berechnen
		        double lohnsteuer = berechneLohnsteuer(bruttogehalt, steuerklasse);
		        
		        // Kirchensteuer berechnen (Prozentsatz der Lohnsteuer)
		        double kirchensteuer = lohnsteuer * (kirchensteuersatz / 100.0);
		        
		        // Nettogehalt berechnen
		        double nettogehalt = bruttogehalt - gesamtSV - lohnsteuer - kirchensteuer;
		        double jahresNetto = nettogehalt * 12;
		        
		        // Ausgabe
		        ausgabeErgebnis(bruttogehalt, steuerklasse, krankenversicherung, 
		                       rentenversicherung, arbeitslosenversicherung, 
		                       pflegeversicherung, gesamtSV, lohnsteuer, 
		                       kirchensteuer, nettogehalt, jahresNetto);
		    }
		    
		    /**
		     * Berechnet die Lohnsteuer basierend auf der Steuerklasse
		     * Vereinfachte Berechnung mit pauschalen Sätzen
		     * 
		     * @param bruttogehalt Monatliches Bruttogehalt
		     * @param steuerklasse Steuerklasse (1-4)
		     * @return Lohnsteuer in Euro
		     */
		    private double berechneLohnsteuer(double bruttogehalt, int steuerklasse) {
		        double steuersatz;
		        
		        switch (steuerklasse) {
		            case 1:
		            case 2:
		                steuersatz = LOHNSTEUER_KLASSE_I;
		                break;
		            case 3:
		                steuersatz = LOHNSTEUER_KLASSE_III;
		                break;
		            case 4:
		                steuersatz = LOHNSTEUER_KLASSE_IV;
		                break;
		            default:
		                steuersatz = LOHNSTEUER_KLASSE_I;
		        }
		        
		        return bruttogehalt * (steuersatz / 100.0);
		    }
		    
		    /**
		     * Gibt das Berechnungsergebnis formatiert aus
		     */
		    private void ausgabeErgebnis(double bruttogehalt, int steuerklasse,
		                                 double krankenversicherung, double rentenversicherung,
		                                 double arbeitslosenversicherung, double pflegeversicherung,
		                                 double gesamtSV, double lohnsteuer, double kirchensteuer,
		                                 double nettogehalt, double jahresNetto) {
		        
		        System.out.println("\n\n==============================================");
		        System.out.println("           GEHALTSABRECHNUNG");
		        System.out.println("==============================================");
		        System.out.printf("Bruttogehalt (monatlich):      %10.2f €\n", bruttogehalt);
		        System.out.printf("Steuerklasse:                  %10s\n", 
		                         romanZahl(steuerklasse));
		        System.out.println("----------------------------------------------");
		        
		        System.out.println("\nSOZIALVERSICHERUNG:");
		        System.out.printf("  Krankenversicherung:         %10.2f €\n", krankenversicherung);
		        System.out.printf("  Rentenversicherung:          %10.2f €\n", rentenversicherung);
		        System.out.printf("  Arbeitslosenversicherung:    %10.2f €\n", arbeitslosenversicherung);
		        System.out.printf("  Pflegeversicherung:          %10.2f €\n", pflegeversicherung);
		        System.out.printf("  Gesamt Sozialversicherung:   %10.2f €\n", gesamtSV);
		        
		        System.out.println("\nSTEUERN:");
		        System.out.printf("  Lohnsteuer:                  %10.2f €\n", lohnsteuer);
		        System.out.printf("  Kirchensteuer:               %10.2f €\n", kirchensteuer);
		        
		        System.out.println("==============================================");
		        System.out.printf("NETTOGEHALT (monatlich):       %10.2f €\n", nettogehalt);
		        System.out.printf("NETTOGEHALT (jährlich):        %10.2f €\n", jahresNetto);
		        System.out.println("==============================================");
		        
		        // Zusätzliche Statistik
		        double abzugsquote = ((bruttogehalt - nettogehalt) / bruttogehalt) * 100;
		        System.out.printf("\nAbzugsquote: %.2f%%\n", abzugsquote);
		    }
		    
		    /**
		     * Hilfsmethode zur Umwandlung arabischer in römische Zahlen (I-IV)
		     */
		    private String romanZahl(int zahl) {
		        switch (zahl) {
		            case 1: return "I";
		            case 2: return "II";
		            case 3: return "III";
		            case 4: return "IV";
		            default: return String.valueOf(zahl);
		        }
		    }
		}