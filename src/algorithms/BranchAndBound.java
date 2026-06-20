package algorithms;



import model.Item;
import model.Sac;
import java.util.List;

/**
 * Interface représentant un algorithme de résolution du problème du sac à dos
 * utilisant la méthode Branch and Bound.
 * 
 * @inv <pre>
 *     items != null
 *     sac != null
 * </pre>
 * 
 * @cons <pre>
 * $ARGS$ List<Item> items, Sac sac
 * $PRE$
 *     items != null
 *     sac != null
 * $POST$
 *     Renvoie la valeur optimale obtenue par l'algorithme Branch and Bound
 * </pre>
 */
public interface BranchAndBound {

    /**
     * Méthode qui résout le problème du sac à dos avec l'algorithme Branch and Bound.
     * 
     * @param items Liste des items disponibles pour le sac à dos.
     * @param sac Le sac à dos contenant la capacité maximale.
     * @return La valeur maximale du sac à dos après optimisation.
     */
    double solve(List<Item> items, Sac sac);
}