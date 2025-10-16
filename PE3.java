import java.time.Year;
import java.util.Scanner;

public class PE3 {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);

        // Variables
        String NomC = "";
        int Edat = 0;
        String Help = " ", ReHelp = " ";
        double mida = 0.0 , pes = 0.0;
        boolean menu = true;

        // Menu
        while (menu == true) {
            System.out.println("====================");
            System.out.println("HEALTH HELP");
            System.out.println("====================");
            System.out.println("a) Introduir dades");
            System.out.println("b) Modificar dades");
            System.out.println("c) Visualitzar dades");
            System.out.println("d) Sortir");
            System.out.println("====================");
            System.out.print("En que et podem ajudar avui? (a-d): ");
            Help = lector.next().toLowerCase();
            lector.nextLine();
            System.out.println("");

            switch (Help) {
                case "a":
                    try {
                        System.out.println("===================================");
                        System.out.print("Introdueix el teu nom: ");
                        NomC = lector.nextLine().trim();
                        if (NomC.isEmpty()) {
                            System.out.println("Error: El nom no pot quedar buit.");
                            break;
                        }
                        System.out.print("Introdueix la teva edat: ");
                        Edat = lector.nextInt();
                        if (Edat <= 0 || Edat > 120) {
                            System.out.println("Error: L'edat ha de ser un enter positiu ≤ 120.");
                            break;
                        }
                        System.out.print("Introdueix el teu pes(kg): ");
                        pes = lector.nextDouble();
                        if (pes <= 0 || pes > 400) {
                            System.out.println("Error: El pes ha de ser un decimal positiu raonable.");
                            break;
                        }
                        System.out.print("Introdueix la teva alcada(m): ");
                        mida = lector.nextDouble();
                        if (mida < 0.5 || mida > 2.5) {
                            System.out.println("Error: L'alçada ha de ser un decimal positiu entre 0.5 i 2.5 metres.");
                            break;
                        }
                    }
                    catch (Exception e) {
                        System.out.println("S'ha produït un error en introduir les dades.");
                        lector.nextLine();
                    }
                    break;
                case "b":
                    if (NomC.isEmpty()) {
                        System.out.println("No hi ha dades introduïdes.");
                        break;
                    }
                    System.out.println("===================================");
                    System.out.println("Quina dada vols tornar a introudir?");
                    System.out.println("===================================");
                    System.out.println("a) Reintrodueix el teu nom: ");
                    System.out.println("b) Reintrodueix la teva edat: ");                
                    System.out.println("c) Reintrodueix el teu pes(kg): ");               
                    System.out.println("d) Reintrodueix la teva alcada(m): ");
                    System.out.println("===================================");
                    System.out.print("Escull (a-d): ");
                    ReHelp = lector.nextLine();
                    System.out.println("");
                    switch (ReHelp) {
                        case "a":
                            try {
                                System.out.print("Reintrodueix el teu nom (Previ : " + NomC + "): ");
                                NomC = lector.nextLine();
                                if (NomC.isEmpty()) {
                                    System.out.println("Error: El nom no pot quedar buit.");
                                    break;
                                }
                                break;
                            } 
                            catch (Exception e) {
                                System.out.println("S'ha produït un error en introduir les dades.");
                                lector.nextLine(); 
                            }
                            break;
                        case "b":
                            try {
                                System.out.print("Reintrodueix la teva edat (Previ : " + Edat + "): ");
                                Edat = lector.nextInt();
                                if (Edat <= 0 || Edat > 120) {
                                    System.out.println("Error: L'edat ha de ser un enter positiu ≤ 120.");
                                    break;
                                }
                                break;
                            } 
                            catch (Exception e) {
                                System.out.println("S'ha produït un error en introduir les dades.");
                                lector.nextLine();
                            }
                            break;
                        case "c":
                            try {
                                System.out.print("Reintrodueix el teu pes(kg) (Previ : " + pes + "): ");
                                pes = lector.nextDouble();
                                if (pes <= 0 || pes > 400) {
                                    System.out.println("Error: El pes ha de ser un decimal positiu raonable.");
                                    break;
                                }
                                break;
                            } 
                            catch (Exception e) {
                                System.out.println("S'ha produït un error en introduir les dades.");
                                lector.nextLine();
                            }
                            break;
                        case "d":
                            try {
                                System.out.print("Reintrodueix la teva alcada(m) (Previ : " + mida + "): ");
                                mida = lector.nextDouble();
                                if (mida < 0.5 || mida > 2.5) {
                                    System.out.println("Error: L'alçada ha de ser un decimal positiu entre 0.5 i 2.5 metres.");
                                    break;
                                }
                                break;
                            } 
                            catch (Exception e) {
                                System.out.println("S'ha produït un error en introduir les dades.");
                                lector.nextLine();
                                
                            }
                        }
                        break;
                case "c":
                    if (NomC.isEmpty()) {
                        System.out.println("No hi ha dades introduïdes.");
                        break;
                    }
                    // Calculs vista
                    double imc = pes / (mida * mida);
                    String resultatIMC = "";
                    if (imc < 18.5) {
                        resultatIMC = "Pes baix";
                    }
                    else if (imc < 25) {
                        resultatIMC = "Pes normal";
                    }
                    else if (imc < 30){
                        resultatIMC = "Sobrepes";
                    }
                    int FCmax = 220 - Edat;
                    int zonaMin = (int)Math.round(FCmax * 0.5);
                    int zonaMax = (int)Math.round(FCmax * 0.85);
                    double litresR = (pes * 35) / 1000.0;
                    int AnyNaixement = Year.now().getValue() - Edat;
                    System.out.println("======");
                    System.out.println("Dades:");
                    System.out.println("======");
                    System.out.println("Nom: "+ NomC);
                    System.out.println("Edat: "+ Edat + " Anys");
                    System.out.printf("Pes: %.2f kg%n", pes);
                    System.out.printf("Alcada: %.2f m%n", mida);
                    System.out.printf("IMC: %.2f (%s)%n", imc, resultatIMC);
                    System.out.println("Freq. cardíaca màxima: " + FCmax + " bpm");
                    System.out.println("Zona objectiu: " + zonaMin + " - " + zonaMax + " bpm");
                    System.out.printf("Aigua recomanada: %.2f litres/dia%n", litresR);
                    System.out.println("Any de naixement: " + AnyNaixement);
                    System.out.println("");
                    break;
                case "d":
                    System.out.println("===================================");
                    System.out.println("Tancant Menu...");
                    menu = false;
                    break;
                default:
                    System.out.println("");
                    System.out.println("Opció invàlida.");
                    System.out.println("");
                    break;
            }
        }
    }
}
