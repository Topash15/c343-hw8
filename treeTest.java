public class treeTest
{
    public static void main(String[] args)
    {
		AVLTree bst = new AVLTree();
		bst.insert(1);
		bst.insert(2);
		bst.insert(3);
		bst.insert(4);
		bst.insert(5);
		bst.insert(6);
		bst.insert(7);
        bst.insert(8);
		bst.insert(9);
		bst.insert(10);
		bst.insert(11);
		bst.insert(12);
		bst.insert(13);
		bst.insert(14);
        System.out.println("AVL Tree with 14 nodes:");
        bst.printLevelOrder();
        
        bst.remove(14);
        bst.remove(13); 
        bst.remove(9);
        System.out.println("\nAVL Tree with 11 nodes:");
        bst.printLevelOrder();        
    }
}

/*
if your program is implemented correctly, it should display:

AVL Tree with 14 nodes:
8 
4 12 
2 6 10 13 
1 3 5 7 9 11 14 

AVL Tree with 11 nodes:
8 
4 11 
2 6 10 12 
1 3 5 7 
*/
