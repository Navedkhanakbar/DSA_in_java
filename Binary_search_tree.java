import java.util.LinkedList;
import java.util.Queue;

public class Binary_search_tree {
    Tree_Node root;

    public void insert(int value) {
        root = insertrec(root,value);
    }

    public Tree_Node insertrec(Tree_Node root,int value) {
        if (root == null) {
            root = new Tree_Node(value);
            return root;
        }
        if (value < root.data) {
            root.left = insertrec(root.left,value);
        }
        else if (value > root.data) {
            root.right = insertrec(root.right,value);
        }
        return root;
    }


    // inorder (Left,Root,Right)
    public void inorder() {
        inorderRec(root);
        System.out.println();
    }

    public void inorderRec(Tree_Node root) {
        if (root != null) {
            inorderRec(root.left);
            System.out.println(root.data);
            inorderRec(root.right);
        }
    }


    //pre-order (Root,Left,Right)

    public void preorder() {
        preorderRec(root);
        System.out.println();
    }

    public void preorderRec(Tree_Node root) {
        if (root != null) {
            System.out.println(root.data);
            preorderRec(root.left);
            preorderRec(root.right);
        }
    }

    // post-order (Left,Right,Root)

    public void postorder() {
        postorderRec(root);
        System.out.println();
    }

    public void postorderRec(Tree_Node root) {
        if (root != null) {
            postorderRec(root.left);
            postorderRec(root.right);
            System.out.println(root.data);
        }
    }

    // search by key
    public boolean searchk(int key) {
        return searchrec(root,key);
    }

    private boolean searchrec(Tree_Node root,int key) {
        if (root == null) return false;

        if (root.data == key) return true;

        else if (key < root.data) return searchrec(root.left,key);
        else return searchrec(root.right,key);
    }



    // delete by key
    public void delete(int key) {
        root = deleterec(root,key);
    }

    private Tree_Node deleterec(Tree_Node root,int key) {
        if (root == null) {
            return null;
        }

        if (key < root.data) {
            root.left = deleterec(root.left,key);
        } else if (key> root.data) {
            root.right = deleterec(root.right,key);
        }
        else {
            //case 1 & 2 : 0 or 1 children.
            if (root.left == null) {
                return root.right;
            }
            else if (root.right == null) {
                return root.left;
            }
            //case 3: they have two children.
            root.data = minvalue(root.right);
            root.right = deleterec(root.right,root.data);
        }
        return root;
    }

    private int minvalue(Tree_Node root) {
        int minval = root.data;
        while (root.left != null) {
            minval = root.left.data;
            root = root.left;
        }
        return minval;
    }


    public void levelorder() {
        if (root == null) return;

        Queue<Tree_Node> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            Tree_Node current = queue.poll();
            System.out.println(current.data+" ");

            if (current.left != null) queue.add(current.left);
            if (current.right != null) queue.add(current.right);
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Binary_search_tree tree = new Binary_search_tree();

        int[] values = {10,30,20,20,40,50,70,80};
        for (int val: values) {
            tree.insert(val);
        }

        System.out.println("Inorder: ");
        tree.inorder();

        System.out.println("Pre-order: ");
        tree.preorder();

        System.out.println("Post-order: ");
        tree.postorder();


        boolean tf = tree.searchk(20);

        System.out.println(tf);

//        tree.delete(10);
//
//        tree.inorder();

        tree.levelorder();

    }
}
