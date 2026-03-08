import java.util.ArrayList;
import java.util.Scanner;
public class Interface {
    public static void lanceur(){
        ArrayList<ArrayList<Integer>> grille = new ArrayList<ArrayList<Integer>>();
        grille = LesMethodesAlgo.creationGrille();
        grille = LesMethodesAlgo.initialiserPlateau(grille);
        LesMethodesAffichage.afficherPlateauPourTest(grille);
        /*grille.get(5).set(3, 2);
        grille.get(4).set(3, 2);
        grille.get(3).set(2, 2);
        grille.get(6).set(3, 0);*/
        int idJ=1;

        while (LesMethodesAlgo.gagnant(grille) == -1) {
            System.out.println("Au tour du Joueur " + idJ);
            LesMethodesAffichage.afficherPlateau(grille, idJ);
            int[][] tabSaisie = saisie(idJ, grille);
            //System.out.println("dans tab " + LesMethodesAlgo.dansTab(tabSaisie));

            int[][] tabCoordArrivee= LesMethodesAlgo.coordoArrivee(tabSaisie);
            while (!LesMethodesAlgo.aLeDroit(tabSaisie, idJ, grille) || LesMethodesAlgo.dansTabViaTabSaisie(tabSaisie)!=-1 || LesMethodesAlgo.dansTab(tabCoordArrivee)!=-1 || !LesMethodesAlgo.deplacement(grille, tabSaisie, idJ)) {
                System.out.println("la saisie n'est pas correct mouvement impossible");
                LesMethodesAffichage.afficherPlateau(grille, idJ);
                tabSaisie = saisie(idJ, grille);
            }
            //changement de joueur
            if (idJ==1) idJ=2;
            else idJ=1;
        }
        if (LesMethodesAlgo.gagnant(grille) != -1) {
            System.out.println("bravo le joueur " + LesMethodesAlgo.gagnant(grille) + " à gagné");
        }
    }


    //demande saisie de la case renvoi un tableau qui contient le joueur, la lettre, le chiffre
    public static int[][] saisie(int idJ, ArrayList<ArrayList<Integer>> grille) {
        String entreeCases, entreeDirection;
        char[] saisie= new char[3];
        int nbBoule;
        Scanner sc = new Scanner(System.in).useDelimiter("\n");
        System.out.print("Entrez les coordonnées des boules (ex: a1 a2) : ");
        entreeCases = sc.nextLine().toLowerCase();
        entreeCases = entreeCases.replaceAll("\\s", "");
        while (!LesMethodesAlgo.saisieForcee(grille, entreeCases, idJ)) {
            System.out.println("Mauvaise saisie");
            System.out.println("Entrez les coordonnées des boules (ex: a1 a2) : ");
            entreeCases = sc.nextLine().toLowerCase();
        }
        System.out.print("Dans quel direction souhaitez vous bouger (gauche=g,droite=d, gauche bas= gb, droite bas= db, gauche haut= gh, droite haut= dh) ");
        entreeDirection=sc.nextLine().toLowerCase();
        while (!LesMethodesAlgo.saisieForceeDirection(entreeDirection)) {
            System.out.println("Mauvaise saisie");
            System.out.print("Dans quel direction souhaitez vous bouger (gauche=g,droite=d, gauche bas= gb, droite bas= db, gauche haut= gh, droite haut= dh)");
            entreeDirection=sc.nextLine().toLowerCase();
        }
        int[][] tabCase = new int[(entreeCases.length()/2)][2];
        int[][] saisieTab = new int[(entreeCases.length()/2)+1][2];
        for (int index=0; index<entreeCases.length(); index+=2) {
            int  l = entreeCases.charAt(index+1) ;
            int c = entreeCases.charAt(index) ;
            tabCase[index/2] = LesMethodesAlgo.coordoToLigneColonne(l, c);
        }
        LesMethodesAlgo.tabTrieur(tabCase);
        for (int index=0; index<tabCase.length; index++) {
            saisieTab[index] = tabCase[index];
        }
        int[] direction= new int[2];
        if(entreeDirection.charAt(0)=='g') direction[0] = -1;
        else direction[0]=1;
        if(entreeDirection.length()>1) {
            if (entreeDirection.charAt(1) == 'b') direction[1] = 1;
            else direction[1] = -1;
        }
        saisieTab[saisieTab.length-1] = direction;
        return saisieTab;
    }


}