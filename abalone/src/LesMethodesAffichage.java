import java.util.ArrayList;

public class LesMethodesAffichage {
    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";
    public static final String PURPLE = "\u001B[35m";
    public static final String CYAN = "\u001B[36m";

    public static void afficherPlateau(ArrayList<ArrayList<Integer>> grille, int idJ) {
        if (idJ==1) afficherPlateauJ1(grille);
        else afficherPlateauJ2(grille);
    }

    public static void afficherPlateauJ1(ArrayList<ArrayList<Integer>> grille) {
        System.out.print("             ");
        char c = 'a';
        for (; c<'e'+1; c++) {
            System.out.print(YELLOW + c + "   " + RESET);
        }
        System.out.println();
        for (int ligne=0; ligne<grille.size(); ligne++) {
            for (int espace=0; espace<((9-grille.get(ligne).size())); espace++) {
                System.out.print("  ");
            }
            System.out.print(GREEN + ligne + "  " + RESET);
            for(int colonne=0; colonne<grille.get(ligne).size(); colonne++) {
                if (grille.get(ligne).get(colonne) == 1) System.out.print(RED+'@');
                else if (grille.get(ligne).get(colonne) == 2) System.out.print(BLUE+'0');
                System.out.print(RESET);
                if (grille.get(ligne).get(colonne) == 0) System.out.print('+');

                if (colonne<grille.get(ligne).size()-1) System.out.print("   ");
                else if (c<'j'){
                    System.out.print(YELLOW + "   " + c + RESET);
                    c++;
                }
            }
            System.out.println();
        }
    }
    public static void afficherPlateauJ2(ArrayList<ArrayList<Integer>> grille) {
        char c = 'a';
        System.out.println();
        for (int ligne = 0; ligne < grille.size(); ligne++) {
            for (int espace = 0; espace < ((9 - grille.get(ligne).size())); espace++) {
                System.out.print("  ");
            }
            if (ligne>4) {System.out.print(YELLOW + c + "   " + RESET); c++;}
            else System.out.print("   " + " ");
            for (int colonne = 0; colonne < grille.get(ligne).size(); colonne++) {
                if (grille.get(ligne).get(colonne) == 1) System.out.print(RED + '@');
                else if (grille.get(ligne).get(colonne) == 2) System.out.print(BLUE + '0');
                System.out.print(RESET);
                if (grille.get(ligne).get(colonne) == 0) System.out.print('+');

                if (colonne < grille.get(ligne).size() - 1) System.out.print("   ");
            }
            System.out.print(GREEN + "  " + ligne + RESET);
            System.out.println();
        }
        System.out.print("          ");
        for (; c < 'i' + 1; c++) {
            System.out.print(YELLOW + c + "   " +  RESET);
        }
        System.out.println();
    }
    public static void afficherPlateauPourTest(ArrayList<ArrayList<Integer>> grille) {
        System.out.print("             ");
        char c = 'a';
        for (; c<'e'+1; c++) {
            System.out.print(YELLOW + c + "   " + RESET);
        }
        System.out.println();
        for (int ligne=0; ligne<grille.size(); ligne++) {
            for (int espace=0; espace<((9-grille.get(ligne).size())); espace++) {
                System.out.print("  ");
            }
            System.out.print(GREEN + ligne + "  " + RESET);
            for(int colonne=0; colonne<grille.get(ligne).size(); colonne++) {
                if (grille.get(ligne).get(colonne) == 1) System.out.print(RED+ '1');
                else if (grille.get(ligne).get(colonne) == 2) System.out.print(BLUE+'2');
                System.out.print(RESET);
                if (grille.get(ligne).get(colonne) == 0) System.out.print('0');

                if (colonne<grille.get(ligne).size()-1) System.out.print("   ");
                else if (c<'j'){
                    System.out.print(YELLOW + "   " + c + RESET);
                    c++;
                }
            }
            System.out.println();
        }
    }

}
