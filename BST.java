import java.lang.reflect.Array;
import java.util.ArrayList;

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
        IO.println(tri.remove(550));
        tri.printTree(tri.root, new Trunk(null, "") , false);
        IO.println(tri.search(50));
        IO.println(tri.search(502));
        IO.println(tri.search(508));
        IO.println(tri.toString());


    }
    public BST()
    {
        root = new Node(67);
    }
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



    void insert(int key){
        if(root == null){
            this.root = new Node(key);
        }
        else{
            helperInsert(new Node(key), root);
        }

    }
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
    boolean search(int מפתח){
        return helperSearch(new Node(מפתח), this.root);
    }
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
    int remove(int מפתח){
        if(search(מפתח)){
            return helperRemove(new Node(מפתח), root, 0);
        }
        else{
            return -1;
        }
    }
    int helperRemove(Node key, Node curr, int counter){
        if(curr.right == null && curr.left == null) return -1;
        else if(curr.right != null && curr.right.key == key.key){
            curr.right = null;
            return counter;
        }
        else if(curr.left != null &&  curr.left.key == key.key){
            curr.left = null;
            return counter;
        }
        else if(key.key > curr.key){
            return helperRemove(key, curr.right, counter + 1);
        }
        else{
            return helperRemove(key, curr.left, counter + 1);
        }
    }
    public String toString(){
        String str = "";

        ArrayList<ArrayList<Integer>> list = helperToString(this.root, 0, new ArrayList<ArrayList<Integer>>());
        return list.toString();
    }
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
