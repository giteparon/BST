//optimal optimal optimal
//name: amir (turing) m
//this code is a BST class
import java.util.ArrayList;
//testing and stuff, pre: IO is defined, post: prints all testing and inserts all the values into the tree
class BST {
    Node root;
    public static void main(String[] args){
        BST tri = new BST();
        tri.insert(54);
        tri.insert(5023);
        tri.insert(570);
        tri.insert(520);
        tri.insert(508);
        tri.insert(501);
        tri.insert(590);
        tri.insert(503);
        tri.insert(550);
        tri.insert(540);
        tri.insert(500);
        tri.insert(506);
        tri.insert(570);
        tri.insert(650);
        tri.insert(50);
        tri.insert(850);
        tri.printTree(tri.root, new Trunk(null, "") , false);
        IO.println(tri.root.key);
        IO.println(tri.remove(501));
        tri.printTree(tri.root, new Trunk(null, "") , false);
        IO.println(tri.search(50));
        IO.println(tri.search(502));
        IO.println(tri.search(508));
        IO.println(tri.toString());


    }
    //pre: nothing post: inserts a root value into the tree used to test for the print
    public BST()
    {
        root = new Node(67);
    }
    //your code
    public boolean isBSTOrNot() {
        return isBSTOrNot(this.root, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    private boolean isBSTOrNot(Node root, int minValue, int maxValue) {
        // check for root is not null or not
        if (root == null) {
            return true;
        }
        // check for current node value with left node value and right node value and recursively check for left sub tree and right sub tree
        if(root.key >= minValue && root.key <= maxValue && isBSTOrNot(root.left, minValue, root.key) && isBSTOrNot(root.right, root.key, maxValue)){
            return true;
        }
        return false;
    }



    // please use the following pieces of code to display your tree in a more easy to follow style (Note* you'll need to place the Trunk class in it's own file)
    public static void showTrunks(Trunk p)
    {
        if (p == null) {
            return;
        }

        showTrunks(p.prev);
        System.out.print(p.str);
    }

    public void printTree(){
        printTree(root, null, false);
    }

    private void printTree(Node root, Trunk prev, boolean isLeft)
    {
        if (root == null) {
            return;
        }

        String prev_str = "    ";
        Trunk trunk = new Trunk(prev, prev_str);

        printTree(root.right, trunk, true);

        if (prev == null) {
            trunk.str = "———";
        }
        else if (isLeft) {
            trunk.str = ".———";
            prev_str = "   |";
        }
        else {
            trunk.str = "`———";
            prev.str = prev_str;
        }

        showTrunks(trunk);
        System.out.println(" " + root.key);

        if (prev != null) {
            prev.str = prev_str;
        }
        trunk.str = "   |";

        printTree(root.left, trunk, false);
    }
    //end of your code

    //pre: bst exists post: if no root then makes a root and otherwise inserts the key using the helper
    void insert(int key){
        if(root == null){
            this.root = new Node(key);
        }
        else{
            helperInsert(new Node(key), root);
        }

    }
    //pre: bst exists
//post: inserts the key into the correct position in the BST. If a node with the same key already exists, does nothing.
    void helperInsert(Node key, Node root){

        if(key.key > root.key){
            if(root.right == null){
                root.right = key;
            }
            else{
                helperInsert(key, root.right);
            }
        }
        else if (key.key < root.key){
            if(root.left == null){
                root.left = key;
            }
            else{
                helperInsert(key, root.left);
            }
        }
        else{
            return;
        }
    }

    //pre: bst exists
//post: returns true if the key exists in the BST, otherwise returns false.
    boolean search(int מפתח){
        return helperSearch(new Node(מפתח), this.root);
    }

    //pre: key is the node being searched for, curr is the current node
//post: returns true if the key is found in the subtree, otherwise returns false.
    boolean helperSearch(Node key, Node curr){
        if(curr == null) return false;
        else if(curr.key == key.key){
            return true;
        }
        else if(key.key > curr.key){
            return helperSearch(key, curr.right);
        }
        else{
            return helperSearch(key, curr.left);
        }
    }

    //pre: bst exists
//post: if the key exists, removes it and returns the number of levels traversed. If it doesn't exist, returns -1.
    int remove(int מפתח){
        if(search(מפתח)){
            return helperRemove(new Node(מפתח), root, 0, null);
        }
        else{
            return -1;
        }
    }

    //pre: key is the node to remove, curr is the current node
//post: removes the node while maintaining BST properties and returns its depth.
// Returns -1 if the key doesn't exist.
    int helperRemove(Node key, Node curr, int counter, Node parent){

        if(curr == null) return -1;
        if(parent == null){

        }
        if(key.key > curr.key){
            return helperRemove(key, curr.right, counter + 1, curr);
        }
        else if(key.key < curr.key){
            return helperRemove(key, curr.left, counter + 1, curr);
        }
        if(curr.left == null && curr.right == null){
            if(parent == null){
                root = null;
                return 0;
            }
            else{
                if(curr.key > parent.key) parent.right = null;
                else{
                    parent.left = null;
                }
            }

        }
        else if(curr.left == null){
            curr.key = curr.right.key;
            curr.left = curr.right.left;
            curr.right = curr.right.right;
        }
        else if(curr.right == null){
            curr.key = curr.left.key;
            curr.right = curr.left.right;
            curr.left = curr.left.left;
        }
        else{
            Node successor = curr.right;
            while(successor.left != null){
                successor = successor.left;
            }
            curr.key = successor.key;
            helperRemove(successor, curr.right, counter + 1, curr);
        }
        return counter;
    }

    //pre: bst exists
//post: returns a String representation of the BST as a list of lists, where each inner list contains the nodes at a particular level.
    public String toString(){
        String str = "";
        if(root == null) return str;

        ArrayList<ArrayList<Integer>> list = helperToString(this.root, 0, new ArrayList<ArrayList<Integer>>());
        ArrayList<Integer> level0 = new ArrayList<>();
        level0.add(root.key);
        list.add(0, level0);
        return list.toString();
    }

    //pre: curr is the current node, counter represents its level, list stores the nodes organized by level
//post: adds the children of each node to the appropriate level in list and returns the completed list.
    ArrayList<ArrayList<Integer>> helperToString(Node curr, int counter, ArrayList<ArrayList<Integer>> list){

        if(curr.right == null && curr.left == null){
            counter = 0;
            return list;
        }
        if(curr.right != null){
            if(list.size() == counter){
                list.add(new ArrayList<Integer>());
            }
            list.get(counter).add(curr.right.key);
            helperToString(curr.right, counter  + 1 , list);
        }
        if(curr.left != null){
            if(list.size() == counter){
                list.add(new ArrayList<Integer>());
            }
            list.get(counter).add(curr.left.key);
            helperToString(curr.left,counter + 1,  list);
        }
        return list;
    }

}
