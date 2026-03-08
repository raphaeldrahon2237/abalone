public class FonctionDeCon {
    public static void afficherTab1d(int[] tab) {
        System.out.print("[");
        for (int element : tab) {
            System.out.print(element + ", ");
        }
        System.out.println("]");
    }
    public static void afficherTab2d(int[][] tab) {
        System.out.print("[");
        for (int[] sousTab : tab) {
            for (int i=0; i<sousTab.length; i++) {
                if (i==0) System.out.print("[");
                System.out.print(sousTab[i]);
                if (i<sousTab.length-1) System.out.print(",");
                else System.out.print("]");
            }
        }
        System.out.println("]");
    }
    public static void afficherTab2dWText(String text, int[][] tab) {
        System.out.print(text + " = ");
        System.out.print("[");
        for (int[] sousTab : tab) {
            for (int i=0; i<sousTab.length; i++) {
                if (i==0) System.out.print("[");
                System.out.print(sousTab[i]);
                if (i<sousTab.length-1) System.out.print(",");
                else System.out.print("]");
            }
        }
        System.out.println("]");
    }
}
