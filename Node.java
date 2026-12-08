public class Node{
    int key;
    Node left, right;

    public Node(int item)
    {
        key = item;
        left = right = null;
    }
    public void selfDestruct(){
        IO.println("destroying: " + key);
        this.left = null;
        this.right = null;
        this.key = 1;
    }

}
