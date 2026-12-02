package DSA.tree;

import java.util.*;

public class binaryTree {
    //node class
    static class Node{
        int data;
        Node left;
        Node right;
        Node (int data){
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }
    
    //binary tree
    static class BinaryTree{
        static int idx = -1;
        //build tree from preorder 
        public static Node buildTree(int nodes[]){
            idx++;
            if(nodes[idx] == -1){
                return null;
            }
            Node newNode = new Node(nodes[idx]);
            newNode.left = buildTree(nodes);
            newNode.right = buildTree(nodes);
            return newNode;
            
        }
    }

    // preorder 
    public static void preorder(Node root){
        if (root == null){
            return;
        }
        System.out.print(root.data);
        preorder(root.left);
        preorder(root.right);
    }
    
    //inorder
    public static void inorder(Node root){
        if (root == null){
            return;
        }
        inorder(root.left);
        System.out.print(root.data);
        preorder(root.right);
    }
    
    //postorder 
    public static void postorder(Node root){
        if (root == null){
            return;
        }
        
        postorder(root.left);
        postorder(root.right);
        System.out.print(root.data);
    }

    //level order 
    public static void levelOrder(Node root){
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        q.add(null);

        while (!q.isEmpty()){
            Node currNode = q.remove();
            if(currNode == null){
                System.out.println();
                if(q.isEmpty()){
                    break;
                }else{
                    q.add(null);
                }
            }else{
                System.out.print(currNode.data+" ");
                if(currNode.left != null){
                    q.add(currNode.left);
                }
                if(currNode.right != null){
                    q.add(currNode.right);
                }
            }
        }
    }

    //count of nodes  O(n)
    public static int countOfNodes(Node root){
        if (root == null){
            return 0;
        }
        int leftNodes = countOfNodes(root.left);
        int rightNodes = countOfNodes(root.right);

        return leftNodes + rightNodes+ 1;
    }

    // sum of nodes O(n)
    public static int sumOfNodes(Node root){
        if (root == null){
            return 0;
        }
        int leftSum = sumOfNodes(root.left);
        int rightSum = sumOfNodes(root.right);

        return leftSum + rightSum+ root.data;
    }
    
    // height of tree 
    public static int height(Node root){
        if (root == null){
            return 0;
        }
        int leftHeight = height(root.left);
        int rightHeight = height(root.right);

        return Math.max(leftHeight, rightHeight) + 1 ;
    }

    //Diameter of tree = 5 o(n^2)
    public static int diameter(Node root){
        if (root == null){
            return 0;
        }
        int diam1 = diameter(root.left);
        int diam2 = diameter(root.right);
        int diam3 = height(root.left) + height(root.right) +1 ;

        int diam = Math.max(diam3, Math.max(diam1, diam2));
        return diam;
    
    }

    // diameter approach 2 O(n)
    static class TreeInfo{
        int ht;
        int diam;
        TreeInfo(int ht, int diam){
            this.ht = ht;
            this.diam = diam;
        }
    }

    public static TreeInfo diameter2(Node root){
        if (root == null){
            return new TreeInfo(0, 0);
        }
        TreeInfo left = diameter2(root.left);
        TreeInfo right = diameter2(root.right);

        int myHeight = Math.max(left.ht, right.ht) + 1;

        int diam1  = left.diam;
        int diam2 = right.diam;
        int diam3 = left.ht + right.ht + 1;

        int myDiam = Math.max(Math.max(diam1, diam2), diam3);

        TreeInfo myInfo = new TreeInfo(myHeight, myDiam);
        return myInfo;
    }

//     // subtree of another tree
//     public boolean isIdentical(TreeNode root,TreeNode subRoot){
//        if(subRoot == null && root == null){
//            return true;
//        }
//        if(root == null || subRoot == null){
//            return false;
//        }
//        if(root.val == subRoot.val){
//            return isIdentical(root.left, subRoot.left) && isIdentical(root.right, subRoot.right);
//        }
//        return false;
//    }

//    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
//        if(subRoot == null){
//            return true;
//        }
//        if(root == null){
//            return false;
//        }
//        if(isIdentical(root, subRoot)){
//            return true;
//        }
//        return isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot);
//    }





    @SuppressWarnings("static-access")
    public static void main(String args[]){
        int nodes [] = {1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
        BinaryTree tree = new BinaryTree();
        Node root = tree.buildTree(nodes);

        System.out.print("root ->");
        System.out.println(root.data);
        
        System.out.println();
        System.out.print("preorder -> ");
        preorder(root);
        
        System.out.println();
        System.out.print("inorder -> ");
        inorder(root);
        
        System.out.println();
        System.out.print("postorder -> ");
        postorder(root);
        
        System.out.println();
        System.out.println("level order ->");
        levelOrder(root);

        
        System.out.println("count of nodes -> " + countOfNodes(root));

        System.out.println("sum of nodes ->"+ sumOfNodes(root));

        System.out.println("height -> " + height(root));

        System.out.println("diameter (approach 1)->" + diameter(root));

        System.out.println("diameter (approach 2)->" + diameter2(root).diam);

        
        
    }
    
}
