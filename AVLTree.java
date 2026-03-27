public class AVLTree {
    private AVLTreeNode root;

    public AVLTree() {
        root = null;
    }

    public void insert(int n) {
        root = insert_to_subtree(n, root);
    }

    public void remove(int n) {
        root = remove_from_subtree(n, root);
    }

    private AVLTreeNode insert_to_subtree(int n, AVLTreeNode t) {
        if (t == null) {
            t = new AVLTreeNode(n);
        } else if (n < t.value) {
            t.left = insert_to_subtree(n, t.left);
        } else if (n > t.value) {
            t.right = insert_to_subtree(n, t.right);
        }
        // else same value found, do not need to insert

        t = reBalance(t); // rebalance the node after insert operation
        return t;
    }

    public AVLTreeNode remove_from_subtree(int n, AVLTreeNode t) {
        if (t == null)
            t = t; // empty subtree; nothing to remove
        else if (n < t.value) {
            t.left = remove_from_subtree(n, t.left);
        } else if (n > t.value) {
            t.right = remove_from_subtree(n, t.right);
        } else // find the node to remove
        {
            if (t.left != null && t.right != null) // two children
            {
                t.value = findMin(t.right).value;
                t.right = remove_from_subtree(t.value, t.right);
            } else if (t.left != null) // one chiild
            {
                t = t.left;
            } else if (t.right != null) // one child
            {
                t = t.right;
            } else
                t = null; // no child; remove this node
        }

        t = reBalance(t); // rebalance the node after remove operation
        return t;
    }

    ////////////////////////////////////////////////////////
    // rebalance the tree rooted in t
    private AVLTreeNode reBalance(AVLTreeNode t) {
        if (t == null)
            return t;

        update_height(t);

        /////////////////
        // your code goes here to rebalance subtree t
        /*
         * You need to call methods:
         * CW_Rotation(AVLTreeNode)
         * CCW_Rotation(AVLTreeNode)
         */
        // there are four conditions:
        // 1. single left rotation;
        // 2. single right rotation;
        // 3. double: left right rotation
        // 4. double: right left rotation

        // recursive
        

        if (balance_condition(t) < -1){
            if(balance_condition(t.right) <= 0){
                t = CCW_Rotation(t);
            } else {
                t.right = CW_Rotation(t.right);
                t = CCW_Rotation(t);
            }
        }
        if(balance_condition(t) > 1){
            if(balance_condition(t.left) >= 0){
                t = CW_Rotation(t);
            } else {
                t.left = CCW_Rotation(t.left);
                t = CW_Rotation(t);
            }
        }

        ////////////////

        return t;
    }
    ////////////////////////////////////

    private AVLTreeNode findMin(AVLTreeNode t) {
        if (t == null)
            return null;
        else {
            if (t.left == null)
                return t;
            else
                return findMin(t.left);
        }
    }

    // calculate the balance condition of a tree rooted in node t)
    int balance_condition(AVLTreeNode t) {
        if (t == null)
            return 0;

        else
            return getHeight(t.left) - getHeight(t.right);
    }

    // return height of this tree
    int getHeight() {
        return getHeight(root);
    }

    // read the height of a node
    int getHeight(AVLTreeNode t) {
        if (t == null)
            return -1;
        else
            return t.height;
    }

    // clockwise rotation of a node: left rotation
    private AVLTreeNode CW_Rotation(AVLTreeNode t) {
        AVLTreeNode k = t.left;

        t.left = k.right;
        k.right = t;

        update_height(k.right);
        update_height(k);
        return k;
    }

    // counter clockwise rotation of a node: right rotation
    private AVLTreeNode CCW_Rotation(AVLTreeNode t) {
        AVLTreeNode k = t.right;

        t.right = k.left;
        k.left = t;

        update_height(k.left);
        update_height(k);
        return k;
    }

    // re-calculate height of a node
    void update_height(AVLTreeNode t) {
        if (t != null) {
            int h_left = getHeight(t.left);
            int h_right = getHeight(t.right);

            if (h_left > h_right)
                t.height = 1 + h_left;
            else
                t.height = 1 + h_right;
        }
    }

    // For visual illustration. You are not required to know
    // the following two functions
    public void printLevelOrder() {
        int h = getHeight();
        int i;
        for (i = 0; i <= h; i++) {
            printGivenLevel(root, i);
            System.out.println();
        }
    }

    /* Print nodes at a given level */
    void printGivenLevel(AVLTreeNode root, int level) {
        if (root == null)
            return;
        if (level == 0)
            System.out.print(root.value + " ");
        else if (level > 0) {
            printGivenLevel(root.left, level - 1);
            printGivenLevel(root.right, level - 1);
        }
    }
}
