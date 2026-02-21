/*class Node{
    int data;
    Node left,right;
    Node(int d){
        data=d;
        left=right=null;
    }
}
class BStree{
    Node root;
    BStree(int d){
        root=new Node(d);
    }
    Node insert(Node root,int data){
    //static Node insert(Node root,int data){
        if(root == null) return new Node(data);
        else if(root.data>data) root.left=insert(root.left,data);
        else{
            root.right=insert(root.right,data);
        }
        return null;
    }
    void inorder(Node root){
        if(root!=null){
            inorder(root.left);
            System.out.print(root.data+" ");
            inorder(root.right);
        }
    }
    void preorder(Node root){
        if(root!=null){
            System.out.print(root.data+" ");
            preorder(root.left);
            preorder(root.right);
        }
    }
    void postorder(Node root){
        if(root!=null){
            postorder(root.left);
            postorder(root.right);
            System.out.print(root.data+" ");
        }
    }
}
public class BinarySearchTree {
    public static void main(String[] args) {
        BStree bst=new BStree(5);
        bst.insert(bst.root,2);
        bst.insert(bst.root,6);
        bst.inorder(bst.root);
        bst.preorder(bst.root);
        bst.postorder(bst.root);
    }
}*/
// this code reduces the space and time complexity.
class Node{
    int data;
    Node left, right;
    Node (int val){
        data = val;
        left = right = null;
    }
}
public class BinarySearchTree {
    static Node insert(Node root, int val){
        // create a new node if the tree is empty
        if(root == null){
            return new Node(val);
        }
        if(val < root.data){
            root.left = insert(root.left, val);
        }else if(val > root.data){
            root.right = insert(root.right, val);
        } 
        return root;
    }
    static void preorder(Node root){ 
        if(root == null) return;
        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }
    static void inorder(Node root){ 
        if(root == null) return;
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }
    static void postorder(Node root){ 
        if(root == null) return;
        postorder(root.left);
        postorder(root.right);
        System.out.print(root.data + " ");
    }
    static boolean search(Node root,int key){
        if(root==null) return false;
        if(key==root.data) return true;
        else if(key<root.data) return search(root.left,key);
        else return search(root.right,key);
    }
    static Node delete(Node root, int val){
    if(root==null) return null;
    if(val<root.data){
        root.left = delete(root.left, val);
    }else if(val>root.data){
        root.right = delete(root.right, val);
    }else{
        //case 1
        if(root.left==null && root.right==null){
            return null;
        }
        //case 2
        if(root.left==null) return root.right;
        else if(root.right==null) return root.left;
        //case 3
        
    }
    return root;
} 
    public static void main(String[] args){
        Node root = null;
        int[] arr = { 10 , 5 , 15, 3, 7, 12, 18 };
        for(int v : arr){
            root = insert(root, v);
        } 
        System.out.println("Preorder traversal: " );
        preorder(root);
        System.out.println("\nInorder traversal: " );
        inorder(root);
        System.out.println("\nSearch:"+search(root,12));
    }
    
}
