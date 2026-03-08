import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;

public class LesMethodesAlgoTest {
    @Test
    void verifCoordArrivee() {
        int[][] tabSaisie1db = {{0, 0},{1, 0},{1,1}}; //ligne<4
        int[][] tabSaisie2db = {{4, 1},{4, 6},{1,1}}; //ligne==4
        int[][] tabSaisie3db = {{6, 2},{7, 5},{1,1}}; //ligne>4
        int[][] arrivee1db = {{1,1},{2,1}};
        int[][] arrivee2db = {{5,1},{5,6}};
        int[][] arrivee3db = {{7,2},{8,5}};
        assertArrayEquals(LesMethodesAlgo.coordoArrivee(tabSaisie1db), arrivee1db);
        assertArrayEquals(LesMethodesAlgo.coordoArrivee(tabSaisie2db),arrivee2db);
        assertArrayEquals(LesMethodesAlgo.coordoArrivee(tabSaisie3db), arrivee3db);

        int[][] tabSaisie1gb = {{0, 0},{1, 0},{-1,1}}; //ligne<4
        int[][] tabSaisie2gb = {{4, 1},{4, 6},{-1,1}}; //ligne==4
        int[][] tabSaisie3gb = {{6, 2},{7, 5},{-1,1}}; //ligne>4
        int[][] arrivee1gb = {{1,0},{2,0}};
        int[][] arrivee2gb = {{5,0},{5,5}};
        int[][] arrivee3gb = {{7,1},{8,4}};
        assertArrayEquals(LesMethodesAlgo.coordoArrivee(tabSaisie1gb),arrivee1gb);
        assertArrayEquals(LesMethodesAlgo.coordoArrivee(tabSaisie2gb),arrivee2gb);
        assertArrayEquals(LesMethodesAlgo.coordoArrivee(tabSaisie3gb),arrivee3gb);

        int[][] tabSaisie1d = {{0, 0},{1, 0},{1,0}}; //ligne<4
        int[][] tabSaisie2d = {{4, 1},{4, 6},{1,0}}; //ligne==4
        int[][] tabSaisie3d = {{6, 2},{7, 5},{1,0}}; //ligne>4
        int[][] arrivee1d = {{0,1},{1,1}};
        int[][] arrivee2d = {{4,2},{4,7}};
        int[][] arrivee3d = {{6,3},{7,6}};
        assertArrayEquals(LesMethodesAlgo.coordoArrivee(tabSaisie1d),arrivee1d);
        assertArrayEquals(LesMethodesAlgo.coordoArrivee(tabSaisie2d),arrivee2d);
        assertArrayEquals(LesMethodesAlgo.coordoArrivee(tabSaisie3d),arrivee3d);

        int[][] tabSaisie1g = {{0, 0},{1, 0},{-1,0}}; //ligne<4
        int[][] tabSaisie2g = {{4, 1},{4, 6},{-1,0}}; //ligne==4
        int[][] tabSaisie3g = {{6, 2},{7, 5},{-1,0}}; //ligne>4
        int[][] arrivee1g = {{0,-1},{1,-1}};
        int[][] arrivee2g = {{4,0},{4,5}};
        int[][] arrivee3g = {{6,1},{7,4}};
        assertArrayEquals(LesMethodesAlgo.coordoArrivee(tabSaisie1g),arrivee1g);
        assertArrayEquals(LesMethodesAlgo.coordoArrivee(tabSaisie2g),arrivee2g);
        assertArrayEquals(LesMethodesAlgo.coordoArrivee(tabSaisie3g),arrivee3g);

        int[][] tabSaisie1gh = {{0, 0},{1, 0},{-1,-1}}; //ligne<4
        int[][] tabSaisie2gh = {{4, 1},{4, 6},{-1,-1}}; //ligne==4
        int[][] tabSaisie3gh = {{6, 2},{7, 5},{-1,-1}}; //ligne>4
        int[][] arrivee1gh = {{-1,-1},{0,-1}};
        int[][] arrivee2gh = {{3,0},{3,5}};
        int[][] arrivee3gh = {{5,2},{6,5}};
        assertArrayEquals(LesMethodesAlgo.coordoArrivee(tabSaisie1gh),arrivee1gh);
        assertArrayEquals(LesMethodesAlgo.coordoArrivee(tabSaisie2gh),arrivee2gh);
        assertArrayEquals(LesMethodesAlgo.coordoArrivee(tabSaisie3gh),arrivee3gh);

        int[][] tabSaisie1dh = {{0, 0},{1, 0},{1,-1}}; //ligne<4
        int[][] tabSaisie2dh = {{4, 1},{4, 6},{1,-1}}; //ligne==4
        int[][] tabSaisie3dh = {{6, 2},{7, 5},{1,-1}}; //ligne>4
        int[][] arrivee1dh = {{-1,0},{0,0}};
        int[][] arrivee2dh = {{3,1},{3,6}};
        int[][] arrivee3dh = {{5,3},{6,6}};
        assertArrayEquals(LesMethodesAlgo.coordoArrivee(tabSaisie1dh),arrivee1dh);
        assertArrayEquals(LesMethodesAlgo.coordoArrivee(tabSaisie2dh),arrivee2dh);
        assertArrayEquals(LesMethodesAlgo.coordoArrivee(tabSaisie3dh),arrivee3dh);
    }

    @Test
    void verifdansTab(){
        int[][] coord0derange={{-1,-1},{0,0},{1,0}};
        int[][] coord1derange={{4,5},{10,0},{1,0}};
        int[][] coordToutBon={{6,5},{4,3},{2,0}};
        assertEquals(0,LesMethodesAlgo.dansTab(coord0derange));
        assertEquals(1,LesMethodesAlgo.dansTab(coord1derange));
        assertEquals(-1,LesMethodesAlgo.dansTab(coordToutBon));
    }

    @Test
    void verifgagnant(){
        ArrayList<ArrayList<Integer>> grillegagnant1 = new ArrayList<ArrayList<Integer>>();
        grillegagnant1 = LesMethodesAlgo.creationGrille();
        grillegagnant1 = LesMethodesAlgo.initialiserPlateau(grillegagnant1);
        grillegagnant1.get(6).set(2, 0);
        grillegagnant1.get(6).set(3, 0);
        grillegagnant1.get(6).set(4, 0);
        grillegagnant1.get(7).set(0, 0);
        grillegagnant1.get(7).set(1, 0);
        grillegagnant1.get(7).set(2, 0);

        assertEquals(1,LesMethodesAlgo.gagnant(grillegagnant1));

        ArrayList<ArrayList<Integer>> grillegagnant2 = new ArrayList<ArrayList<Integer>>();
        grillegagnant2 = LesMethodesAlgo.creationGrille();
        grillegagnant1 = LesMethodesAlgo.initialiserPlateau(grillegagnant1);
        grillegagnant2.get(0).set(0, 0);
        grillegagnant2.get(0).set(1, 0);
        grillegagnant2.get(0).set(2, 0);
        grillegagnant2.get(0).set(3, 0);
        grillegagnant2.get(0).set(4, 0);
        grillegagnant2.get(1).set(0, 0);

        assertEquals(2,LesMethodesAlgo.gagnant(grillegagnant2));

        ArrayList<ArrayList<Integer>> grillepasgagnant = new ArrayList<ArrayList<Integer>>();
        grillepasgagnant = LesMethodesAlgo.creationGrille();
        grillepasgagnant = LesMethodesAlgo.initialiserPlateau(grillegagnant1);

        assertEquals(-1,LesMethodesAlgo.gagnant(grillepasgagnant));



    }
}
