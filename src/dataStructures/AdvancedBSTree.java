/*
 * @author André Narquel (67870) a.narquel@campus.fct.unl.pt
 * @author Tomás Silva (68725) tmo.silva@campus.fct.unl.pt
 */

package dataStructures;

public abstract class AdvancedBSTree<K extends Comparable<K>, V> extends BinarySearchTree<K,V>
{
    static final long serialVersionUID = 0L;

    /**
     * Performs a single left rotation rooted at Y node.
     * Node X was a  right  child  of Y before the  rotation,
     * then Y becomes the left child of X after the rotation.
     * @param Y - root of the rotation
     * @pre: Y has a right child
     */
    protected void rotateLeft( BSTNode<Entry<K,V>> Y)
    {
        BSTNode<Entry<K,V>> Z = Y.getParent();
        BSTNode<Entry<K,V>> X = Y.getRight();
        if(Z != null) {
            if (Z.getLeft() == Y) Z.setLeft(X);
            else Z.setRight(X);
            X.setParent(Z);
        }else {
            root = X;
            root.setParent(null);
        }
        Y.setRight(X.getLeft());
        if(X.getLeft() != null)
            X.getLeft().setParent(Y);
        X.setLeft(Y);
        Y.setParent(X);

    }


    /**
     * Performs a single right rotation rooted at Y node.
     * Node X was a  left  child  of Y before the  rotation,
     * then Y becomes the right child of X after the rotation.
     * @param Y - root of the rotation
     * @pre: Y has a left child
     */
    protected void rotateRight( BSTNode<Entry<K,V>> Y)
    {
        BSTNode<Entry<K,V>> Z = Y.getParent();
        BSTNode<Entry<K,V>> X = Y.getLeft();
        if(Z != null) {
            if (Z.getLeft() == Y) Z.setLeft(X);
            else Z.setRight(X);
            X.setParent(Z);
        }else{
            root = X;
            root.setParent(null);
        }
        Y.setLeft(X.getRight());
        if(X.getRight() != null)
            X.getRight().setParent(Y);
        X.setRight(Y);
        Y.setParent(X);


    }

    /**
     * Performs a tri-node restructuring (a single or double rotation rooted at X node).
     * Assumes the nodes are in one of following configurations:
     *
     * @param X - root of the rotation
     * <pre>
     *          z=c       z=c        z=a         z=a
     *         /  \      /  \       /  \        /  \
     *       y=b  t4   y=a  t4    t1  y=c     t1  y=b
     *      /  \      /  \           /  \         /  \
     *    x=a  t3    t1 x=b        x=b  t4       t2 x=c
     *   /  \          /  \       /  \             /  \
     *  t1  t2        t2  t3     t2  t3           t3  t4
     * </pre>
     * @return the new root of the restructured subtree
     */
    protected BSTNode<Entry<K,V>> restructure(BSTNode<Entry<K,V>> X) {
        // the modification of a tree T caused by a trinode restructuring operation
        // can be implemented through case analysis either as a single rotation or as a double rotation.
        // The double rotation arises when position x has the middle of the three relevant keys
        // and is first rotated above its parent Y, and then above what was originally its grandparent Z.
        // In any of the cases, the trinode restructuring is completed with O(1)running time
        BSTNode<Entry<K,V>> Y = X.getParent();
        BSTNode<Entry<K,V>> Z = Y.getParent();

        if(Z.getLeft() == Y && Z.getLeft().getLeft() == X) { //case1
            rotateRight(Z);
            return Y;
        } else if (Z.getLeft() == Y && Z.getLeft().getRight() == X) { //case2
            rotateLeft(Y);
            rotateRight(Z);
            return X;
        } else if (Z.getRight() == Y && Z.getRight().getLeft() == X) { //case3
            rotateRight(Y);
            rotateLeft(Z);
            return X;
        } else if (Z.getRight() == Y && Z.getRight().getRight() == X) { //case4
            rotateLeft(Z);
            return Y;
        }
        return null; //error case
    }

}

