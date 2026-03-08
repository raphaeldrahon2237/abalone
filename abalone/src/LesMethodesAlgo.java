import java.util.ArrayList;

public class LesMethodesAlgo {
    public static final int[] tabLongLigne /*saintTab*/ = { 5, 6, 7, 8, 9, 8, 7, 6, 5};

    public static ArrayList<ArrayList<Integer>> creationGrille() {
        ArrayList<ArrayList<Integer>> grillex = new ArrayList<ArrayList<Integer>>();

        for (int i = 0; i < 9; i++) {
            ArrayList<Integer> inner = new ArrayList<Integer>();
            for (int j = 0; j < tabLongLigne[i]; j++) {
                inner.add(0);
            }
            grillex.add(inner);
        }
        return grillex;
    }

    public static ArrayList<ArrayList<Integer>> initialiserPlateau(ArrayList<ArrayList<Integer>> grille) {
        for (int ligne = 0; ligne < grille.size(); ligne++) {
            for (int colonne = 0; colonne < grille.get(ligne).size(); colonne++) {
                if (ligne < 2) grille.get(ligne).set(colonne, 1);
                else if (ligne == 2 && colonne <= grille.get(ligne).size() / 2 + 1 && colonne >= grille.get(ligne).size() / 2 - 1)
                    grille.get(ligne).set(colonne, 1);
                else if (ligne == 6 && colonne <= grille.get(ligne).size() / 2 + 1 && colonne >= grille.get(ligne).size() / 2 - 1)
                    grille.get(ligne).set(colonne, 2);
                else if (ligne > 6) grille.get(ligne).set(colonne, 2);
                else grille.get(ligne).set(colonne, 0);
            }

        }
        return grille;
    }

    // retourne [ligne, colonne] à partir d'un char ligne (ex '1') et d'une lettre (ex 'a')
    // la signature reste compatible avec les appels existants qui passent des char castés en int
    public static int[] coordoToLigneColonne(int l, int c) {
        int[] tab = new int[2];
        // l est le char chiffre (ex '1') ; c est la lettre (ex 'a')
        int ligne = l - '0';
        int col = c - 'a';
        // ajustement pour la partie droite du plateau hexagonal
        if (ligne > 4) {
            col = col - (ligne - 4);
        }
        tab[0] = ligne;
        tab[1] = col;
        return tab;
    }

    public static int contenuViaCoordo(int[] tab, ArrayList<ArrayList<Integer>> grille) {
        if (tab == null) return -1;
        int r = tab[0];
        int c = tab[1];
        if (r < 0 || r >= grille.size()) return -1;
        if (c < 0 || c >= grille.get(r).size()) return -1;
        return grille.get(r).get(c);
    }

    public static boolean appartientJoueur(ArrayList<ArrayList<Integer>> grille, int idJ, int[] coord) {
        int contenu = contenuViaCoordo(coord, grille);
        return contenu == idJ;
    }

    public static int[] nbPiece(ArrayList<ArrayList<Integer>> grille) {
        int compt1 = 0;
        int compt2 = 0;
        for (ArrayList<Integer> ligne : grille) {
            for (int colonne : ligne) {
                if (colonne == 1) compt1++;
                else if (colonne == 2) compt2++;
            }
        }
        int[] nbPieceDJ = {compt1, compt2};
        //System.out.println("nbPieceDJ = "+nbPieceDJ);
        return nbPieceDJ;
    }

    // renvoi l'id du gagnant -1 si partie tjrs en cours
    public static int gagnant(ArrayList<ArrayList<Integer>> grille) {
        //System.out.println("gagnant debut");
        int[] nbPiecdeDJ = nbPiece(grille);
        if (nbPiecdeDJ[0] < 9){
            //System.out.println("gagnant fin nbPiecdeDJ[0] < 9");
            return 2;
        }
        else if (nbPiecdeDJ[1] < 9) {
            //System.out.println("gagnant fin nbPiecdeDJ[1] < 9");
            return 1;
        }
        else {
            //System.out.println("gagnant fin -1");
            return -1;
        }
    }

    // tri basique de tableaux de coords (par ligne puis colonne)
    public static int[][] tabTrieur(int[][] tab) {
        if (tab == null) return tab;
        for (int i = 0; i < tab.length; i++) {
            for (int index = 0; index < tab.length - 1; index++) {
                if (tab[index][0] > tab[index + 1][0]) {
                    int[] pivot = tab[index + 1];
                    tab[index + 1] = tab[index];
                    tab[index] = pivot;
                } else if (tab[index][0] == tab[index + 1][0] && tab[index][1] > tab[index + 1][1]) {
                    int[] pivot2 = tab[index + 1];
                    tab[index + 1] = tab[index];
                    tab[index] = pivot2;
                }
            }
        }
        return tab;
    }

    public static boolean aLeDroit(int[][] coord, int idJ, ArrayList<ArrayList<Integer>> grille) {
        //System.out.println("a le droit debut");
        boolean voisin = false;
        FonctionDeCon.afficherTab2d(coord);
        for (int i=0; i<coord.length-1; i++) {
            System.out.println("i =" + i);
            if (!appartientJoueur(grille, idJ, coord[i])){
                //System.out.println("a le droit fin faux");
                return false;
            }
        }
        //tabTrieur(coord);
        FonctionDeCon.afficherTab2d(coord);
        if (coord.length-1==1) voisin=true;
        else if (coord.length-1 == 2) {
            int[] dif = new int[2];
            dif[1] = coord[1][0] - coord[0][0];
            dif[0] = coord[1][1] - coord[0][1];
            if (dif[0]==0 && dif[1]==1) {
                if (coord[0][0]<4) dif[0] = -1;
                else dif[0]=1;
            }
            if (dif[0]==1 && (dif[1]==0 || dif[1]==1)) voisin = true;
            else if (dif[0]==-1 && dif[1]==1) voisin=true;
        } else { // ==3 boules
            int[] dif12 = new int[2];
            int[] dif23 = new int[2];
            dif12[0] = coord[1][0] - coord[0][0];
            dif12[1] = coord[1][1] - coord[0][1];
            dif23[0] = coord[2][0] - coord[1][0];
            dif23[1] = coord[2][1] - coord[1][1];
            if (dif12[0]==0 && dif12[1]==1) {
                if (coord[0][0]<4) dif12[0] = -1;
                else dif12[0]=1;
            }
            if (coord[0][0]<4 && coord[2][0]>4){
                if (dif23[0]==1 && dif23[1]==0) dif23[1]=1;
            }
            if (dif23[0]==0 && dif23[1]==1) {
                if (coord[1][0]<4) dif23[0] = -1;
                else dif23[0]=1;
            }
            if ((dif12[0]>=-1 && dif12[0]<=1 && dif23[0]>=-1 && dif23[0]<=1)
                && (dif12[1]>=-1 && dif12[1]<=1 && dif23[1]>=-1 && dif23[1]<=1)
                && (dif12[0]==dif23[0] && dif12[1]==dif23[1])) voisin=true;
        }
        //System.out.println("a le droit fin vois -> " + voisin);
        return voisin;
    }

    public static boolean saisieForcee(ArrayList<ArrayList<Integer>> grille, String saisie, int idJ) {
        saisie = saisie.replaceAll("\\s", "");
        int taille = saisie.length();
        if (saisie.length() > 1 && saisie.length() % 2 == 0 && saisie.length() <= 6) {
            // construire les éléments tab pour vérifier aLeDroit
            String[] tab = new String[saisie.length() / 2];
            for (int index = 0; index < tab.length * 2; index += 2) {
                tab[index / 2] = "" + saisie.charAt(index) + saisie.charAt(index + 1);
            }
            // vérification de caractères
            if (saisie.length() == 2) {
                int[] coord = coordoToLigneColonne(saisie.charAt(1), saisie.charAt(0));
                return appartientJoueur(grille, idJ, coord);
            }
            else {
                int verif = 0;
                for (int i = 0; i < saisie.length(); i += 2) {
                    char letter = saisie.charAt(i);
                    char digit = saisie.charAt(i + 1);
                    System.out.println(digit + " " + i);
                    if (letter >= 'a' && letter <= 'i' && digit >= '0' && digit <= '8') {
                        if (letter <= 'e' && digit - '0' > (4 + (letter - 'a'))) return false;
                        else if (letter > 'e' && digit-'0' < (letter-'e')) return false;
                        else {
                            int[] coord = coordoToLigneColonne(saisie.charAt(1), saisie.charAt(0));
                            if (appartientJoueur(grille, idJ, coord)) verif++;
                        }
                    }
                }
                return verif==saisie.length()/2;
            }

        }
        return false;
    }

    public static boolean saisieForceeDirection(String saisie) {

        if (saisie.length() <= 2) {
            if (saisie.length() == 1) {
                return saisie.charAt(0) == 'g' || saisie.charAt(0) == 'd';
            } else if (saisie.length() == 2) {
                return (saisie.charAt(0) == 'g' || saisie.charAt(0) == 'd')
                        && (saisie.charAt(1) == 'h' || saisie.charAt(1) == 'b');
            }
        }
        return false;
    }

    public static int[][] coordoArrivee(int[][] saisieTab) {
        int[] direction = saisieTab[saisieTab.length-1];
        int[][] tabCoordArrivee = new int[saisieTab.length-1][2];
        for (int indCase=0; indCase<saisieTab.length-1; indCase++) {
            tabCoordArrivee[indCase][0] = saisieTab[indCase][0] + direction[1];
            tabCoordArrivee[indCase][1] = saisieTab[indCase][1] + direction[0];
            if (tabCoordArrivee[indCase][0]<4) {
                if (direction[0]==1 && direction[1]==-1){
                    tabCoordArrivee[indCase][1] = tabCoordArrivee[indCase][1]-1;
                }
                else if (direction[0]==-1 && direction[1]==1) {
                    tabCoordArrivee[indCase][1] = tabCoordArrivee[indCase][1]+1;
                }
            }
            else if (tabCoordArrivee[indCase][0]==4) {
                if (direction[0]==-1 && direction[1]==1) {
                    tabCoordArrivee[indCase][1] = tabCoordArrivee[indCase][1]+1;
                }
                else if (direction[0]==-1 && direction[1]==-1) {
                    tabCoordArrivee[indCase][1] = tabCoordArrivee[indCase][1]+1;
                }
            }
            else {
                if (direction[0]==-1 && direction[1]==-1) {
                    tabCoordArrivee[indCase][1] = tabCoordArrivee[indCase][1]+1;
                }
                else if (direction[0]==1 && direction[1]==1) {
                    tabCoordArrivee[indCase][1] = tabCoordArrivee[indCase][1]-1;
                }
            }
        }
        return tabCoordArrivee;
    }

    //-1 c que c bon
    public static int dansTab(int[][] tabCoord) {
        //System.out.println("dans tab debut");
        if (tabCoord == null) return -1;
        for (int i = 0; i < tabCoord.length; i++) {
            int r = tabCoord[i][0];
            int c = tabCoord[i][1];
            if (r < 0 || r > 8) {
                //System.out.println("dans tab fin faux");
                return i;
            }
            if (c < 0 || c >= tabLongLigne[r]) {
                //System.out.println("dans tab fin faux ");
                return i;
            }
        }
        //System.out.println("dans tab fin vrai ");
        return -1;
    }

    public static int dansTabViaTabSaisie(int[][] tabSaisie){
        //System.out.println("dansTabSaisie debut");
        int res;
        int[][] tabCoord= new int[tabSaisie.length-1][2];
        for(int i=0; i<tabSaisie.length-1;i++){
            for(int j=0; j<2; j++){
                tabCoord[i][j]=tabSaisie[i][j];
                System.out.println(tabCoord[i][j]);
                System.out.println(tabSaisie[i][j]);
            }
        }
        res=dansTab(tabCoord);
        FonctionDeCon.afficherTab2d(tabCoord);
        //System.out.println("dansTabSaisie fin");
        return res;
    }

    public static boolean memeDirection(int[][] tab) {
        if (tab == null || tab.length < 2) return false;
        int difL = tab[1][0] - tab[0][0];
        int difC = tab[1][1] - tab[0][1];
        if (tab[0][0]>4 || tab[1][0]>4) difC+=1;
        /*return (tab[tab.length - 1][0] == difL && tab[tab.length - 1][1] == difC ||
                tab[tab.length - 1][0] == -difL && tab[tab.length - 1][1] == -difC);*/

        if (tab[tab.length-1][1]==1 || (tab[tab.length-1][1]==0 && tab[tab.length-1][0]==1)) {
            int[][] fTabSaisie = new int[2][2];
            fTabSaisie[0] = tab[0];
            fTabSaisie[1] = tab[tab.length-1];

            if (coordoArrivee(fTabSaisie)[0][0]!=tab[1][0] || coordoArrivee(fTabSaisie)[0][1]!=tab[1][1]) return false;

        }
        else {
            int[][] fTabSaisie = new int[2][2];
            fTabSaisie[0] = tab[tab.length-2];
            fTabSaisie[1] = tab[tab.length-1];
            if (coordoArrivee(fTabSaisie)[0][0]!=tab[1][0] || coordoArrivee(fTabSaisie)[0][1]!=tab[1][1]) return false;
        }
        return true;

    }

    public static boolean deplacement(ArrayList<ArrayList<Integer>> grille, int[][] tabSaisie, int idJ) {
        //System.out.println("deplacement debut");
        int[][] tabCoordArrive = coordoArrivee(tabSaisie);
        //etape 1 : suprimer les cases de départ
        for (int index=0; index<tabSaisie.length-1; index++) {
            grille.get(tabSaisie[index][0]).set(tabSaisie[index][1], 0);
        }

        LesMethodesAffichage.afficherPlateau(grille, idJ);
        int indiceBilleDehors = dansTab(tabCoordArrive);
        FonctionDeCon.afficherTab2d(tabSaisie);
        FonctionDeCon.afficherTab2d(tabCoordArrive);
        //System.out.println("indici bille " + indiceBilleDehors);
        if (indiceBilleDehors<0) {
            int nbBilleOposition = pousseePossible(grille, idJ, tabSaisie);
            //etape 2 : faire les deplacement sans obstacle
            if (nbBilleOposition==0 && valAbs(nbBilleOposition)<tabSaisie.length-1) {
                for (int index=0; index<tabCoordArrive.length; index++) {
                    if (tabCoordArrive[index][0]<grille.size()
                            && tabCoordArrive[index][1]<grille.get(tabCoordArrive[index][0]).size())
                        grille.get(tabCoordArrive[index][0]).set(tabCoordArrive[index][1], idJ);
                }
            }
            else if (valAbs(nbBilleOposition)>=tabSaisie.length-1) {
                for (int index=0; index<tabSaisie.length-1; index++) {
                    grille.get(tabSaisie[index][0]).set(tabSaisie[index][1], idJ);
                }
                //System.out.println("depl fin faux");
                return false;
            }
            //etape 3 les deplacement relou
            else {
                int[][] fTabSaisie = new int[valAbs(nbBilleOposition) + 1][2];
                int[][] tempTapSaisie = new int[2][2];
                fTabSaisie[fTabSaisie.length - 1] = tabSaisie[tabSaisie.length - 1];
                tempTapSaisie[1] = tabSaisie[tabSaisie.length - 1];
                int nIdJ;
                if (idJ == 1) nIdJ = 2;
                else nIdJ = 1;
                if (nbBilleOposition < 0 && valAbs(nbBilleOposition) < tabSaisie.length - 1) {
                    tempTapSaisie[0] = tabSaisie[0];
                    for (int index = valAbs(nbBilleOposition) - 1; index >= 0; index--) {
                        tempTapSaisie[0] = coordoArrivee(tempTapSaisie)[0];
                        fTabSaisie[index] = tempTapSaisie[0];
                    }
                    deplacement(grille, fTabSaisie, nIdJ);
                }
                else if (nbBilleOposition > 0 && valAbs(nbBilleOposition) < tabSaisie.length - 1) {
                    tempTapSaisie[0] = tabSaisie[tabSaisie.length - 2];
                    for (int index = 0; index < nbBilleOposition; index++) {
                        tempTapSaisie[0] = coordoArrivee(tempTapSaisie)[0];
                        fTabSaisie[index] = tempTapSaisie[0];
                    }
                    deplacement(grille, fTabSaisie, nIdJ);
                }

                for (int i = 0; i < tabCoordArrive.length; i++) {
                    grille.get(tabCoordArrive[i][0]).set(tabCoordArrive[i][1], idJ);
                }
            }
        }
        else {
            if (indiceBilleDehors==0) {
                //System.out.println("indicebilledehors==0");
                for (int i=1; i<tabCoordArrive.length; i++) {
                    grille.get(tabCoordArrive[i][0]).set(tabCoordArrive[i][1], idJ);
                }
            }
            else {
                for (int i=0; i<tabCoordArrive.length-1; i++) {
                    grille.get(tabCoordArrive[i][0]).set(tabCoordArrive[i][1], idJ);
                }
            }
        }
        //System.out.println("depl fin vrai");
        return true;
    }

    public static int pousseePossible(ArrayList<ArrayList<Integer>> grille, int idJ, int[][] tabSaisie) {
        int[][] tabCoordArrivee = coordoArrivee(tabSaisie);
        //System.out.println("dir " + memeDirection(tabSaisie));
        if (memeDirection(tabSaisie)) {
            if (((tabSaisie[tabSaisie.length-1][1]==-1 || (tabSaisie[tabSaisie.length-1][1]==0 &&  tabSaisie[tabSaisie.length-1][0]==-1))
                    && contenuViaCoordo(tabCoordArrivee[0], grille) == 0)
                    || ((tabSaisie[tabSaisie.length-1][1]==1 ||
                            (tabSaisie[tabSaisie.length-1][1]==0 && tabSaisie[tabSaisie.length-1][0]==1))
                            && contenuViaCoordo(tabCoordArrivee[tabCoordArrivee.length - 1], grille) == 0))
                return 0;

            int count = 0;
            int[][] nTabSaisie = new int[2][2];
            nTabSaisie[1] = tabSaisie[tabSaisie.length - 1];
            if (tabSaisie[tabSaisie.length - 1][1]==1 || (tabSaisie[tabSaisie.length - 1][0]==1 && tabSaisie[tabSaisie.length - 1][1]==0)) {
                int[][] dansTabTab = {tabCoordArrivee[tabCoordArrivee.length - 1]};
                while (contenuViaCoordo(tabCoordArrivee[tabCoordArrivee.length - 1], grille) != 0 && contenuViaCoordo(tabCoordArrivee[tabCoordArrivee.length - 1], grille) != idJ
                        && dansTab(dansTabTab)<0) {
                    nTabSaisie[0] = tabCoordArrivee[tabCoordArrivee.length - 1];
                    tabCoordArrivee = coordoArrivee(nTabSaisie);
                    dansTabTab[0] = tabCoordArrivee[tabCoordArrivee.length - 1];
                    count++;
                }
                if (contenuViaCoordo(tabCoordArrivee[tabCoordArrivee.length - 1], grille)!=0  && dansTab(dansTabTab)<-1) {
                    count += 3;
                }

            }
            else {
                int[][] dansTabTab = {tabCoordArrivee[0]};
                while (contenuViaCoordo(tabCoordArrivee[0], grille) != 0 && contenuViaCoordo(tabCoordArrivee[0], grille) != idJ
                        && dansTab(dansTabTab)<0) {
                    nTabSaisie[0] = tabCoordArrivee[0];
                    tabCoordArrivee = coordoArrivee(nTabSaisie);
                    dansTabTab[0] = tabCoordArrivee[0];
                    count--;
                }
                if (contenuViaCoordo(tabCoordArrivee[0], grille)!=0 && dansTab(dansTabTab)<-1) {
                    count -= 3;
                }
            }
            return count;
        }
        else {
            for (int index=0; index<tabCoordArrivee.length; index++) {
                if (contenuViaCoordo(tabCoordArrivee[index], grille) !=0)
                    return 4;
            }
        }

        return 0;
    }

    public static int valAbs(int a) {
        if (a<0) a = -a;
        return a;
    }
}