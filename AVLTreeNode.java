public class AVLTreeNode
{
    public int value; // key used in binary search tree
    public int height; // record the height of the subtree rooted in this node
    public AVLTreeNode left;
    public AVLTreeNode right;
    
    public AVLTreeNode(int value)
    {
	this.value = value;
        this.height = 0;
	this.left = null;
	this.right = null;
    }
}
