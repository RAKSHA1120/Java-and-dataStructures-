class Node{
    int data;
    Node left,right;
    Node(int d){
        data=d;
        left=right=null;
    }
}
class Btree{
    Node root;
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
            boolean Search(int target,Node root){
                if(root==null){
                    return false;
                }
                if(root.data==target)return true;
                else{
                    return Search(target, root.left) || Search(target, root.right);
                }
            }
}
public class BinaryTree {
    public static void main(String[] args) {
        Btree bt=new Btree();
        bt.root=new Node(1);
        bt.root.left=new Node(2);
        bt.root.right=new Node(3);
        bt.root.left.left=new Node(4);
        bt.root.left.right=new Node(5);
        System.out.println("Inorder traversal:");
        bt.inorder(bt.root);
        System.out.println("\nPreorder traversal:");
        bt.preorder(bt.root);
        System.out.println("\nPostorder traversal:");
        bt.postorder(bt.root);
        int target=5;
        if(bt.Search(target, bt.root)){
            System.out.println("\nElement "+target+" found in the tree.");
        }
        else{
            System.out.println("\nElement "+target+" not found in the tree.");
        }  
    }
}
