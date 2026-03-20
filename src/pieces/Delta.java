package pieces;

/**
 * Egy matematikai vektor a mozgásra.
 * A két pozíció koordinátái különbségeit tárolja.
 */
public class Delta {
    private final int x;
    private final int y;

    /**
     * Delta konsruktora.
     * @param x1 kezdő pont x koordinátája.
     * @param y1 kezdő pont y koordinátája.
     * @param x2 végső pont x koordinátája.
     * @param y2 végső pont y koordinátája.
     */
    public Delta(int x1, int y1, int x2, int y2) {
        x = x2 - x1;
        y = y2 - y1;
    }

    /**
     * @return visszaadja az x-ek különbségét.
     */
    public int getX() {
        return x;
    }

    /**
     * @return visszaadja az y-ok különbségét.
     */
    public int getY() {
        return y;
    }
}

