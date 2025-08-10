
import java.util.*;

public class BinaryTreeB {

    static class Node {

        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
        }
    }

    static class BinaryTree {

        public Node buildTree(int[] nodes) {
            return buildTreeHelper(nodes, new int[]{-1});
        }

        private Node buildTreeHelper(int[] nodes, int[] idx) {
            idx[0]++;
            if (nodes[idx[0]] == -1) {
                return null;
            }
            Node newNode = new Node(nodes[idx[0]]);
            newNode.left = buildTreeHelper(nodes, idx);
            newNode.right = buildTreeHelper(nodes, idx);
            return newNode;
        }

        public static void preorder(Node root) {
            if (root == null) {

                return;
            }
            System.out.print(root.data + " ");
            preorder(root.left);
            preorder(root.right);
        }

        public static void inorder(Node root) {
            if (root == null) {
                return;
            }
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }

        public static void postorder(Node root) {
            if (root == null) {
                return;
            }
            postorder(root.left);
            postorder(root.right);
            System.out.print(root.data + " ");
        }

        public static void levelOrder(Node root) {

            if (root == null) {
                return;
            }
            Queue<Node> q = new LinkedList<>();
            q.add(root);
            q.add(null);
            while (!q.isEmpty()) {
                Node currNode = q.remove();
                if (currNode == null) {
                    System.out.println();
                    if (q.isEmpty()) {
                        break;
                    } else {
                        q.add(currNode);
                    }
                } else {
                    System.out.print(currNode.data + " ");
                    if (currNode.left != null) {
                        q.add(currNode.left);
                    }
                    if (currNode.right != null) {
                        q.add(currNode.right);
                    }
                }

            }
        }

        public static void levelOrder2(Node root) {
            if (root == null) {
                return;
            }
            Queue<Node> q = new LinkedList<>();
            q.add(root);
            while (!q.isEmpty()) {
                int levelSize = q.size();
                while (levelSize != 0) {
                    Node currNode = q.remove();
                    System.out.print(currNode.data + " ");
                    if (currNode.left != null) {
                        q.add(currNode.left);
                    }
                    if (currNode.right != null) {
                        q.add(currNode.right);
                    }
                    levelSize--;
                }
                System.out.println();
            }
        }

        public static void Kthlevel(Node root, int k) {
            if (root == null || k < 1) {
                return;
            }
            Queue<Node> q = new LinkedList<>();
            q.add(root);
            int level = 1;
            while (!q.isEmpty()) {
                int levelSize = q.size();
                    if (level == k) {
                        for (int i = 0; i < levelSize; i++) {
                            Node curr = q.remove();
                            System.out.print(curr.data + " ");

                        }
                        System.out.println();
                        return;
                    }
                    for (int i = 0; i < levelSize; i++) {
                        Node curr = q.remove();

                        if (curr.left != null) {
                            q.add(curr.left);
                        }
                        if (curr.right != null) {
                            q.add(curr.right);
                        }
                    }
                
                
                level++;
            }
            System.out.println();
        }
        public static void KthlevelRecusrive(Node root, int level, int k){
            if(root==null){
                return;

            }
            

            if(level==k){
                System.out.print(root.data+" ");
              return;
            }
            KthlevelRecusrive(root.left, level+1, k);
            KthlevelRecusrive(root.right, level+1, k);
            
        }

        public static int height(Node root) {
            if (root == null) {
                return 0;
            }
            int leftHeight = height(root.left);
            int rightHeight = height(root.right);
            return Math.max(leftHeight, rightHeight) + 1;

        }

        public static int count(Node root) {
            if (root == null) {
                return 0;
            }
            int leftCount = count(root.left);
            int rightCount = count(root.right);
            return leftCount + rightCount + 1;

        }

        public static int sum(Node root) {
            if (root == null) {
                return 0;
            }
            int leftSum = sum(root.left);
            int rightSum = sum(root.right);
            return leftSum + rightSum + root.data;

        }

        public static int diameter(Node root) {//O(N^2)
            if (root == null) {
                return 0;
            }
            int leftDiam = diameter(root.left);
            int rightDiam = diameter(root.right);
            int leftHeight = height(root.left);
            int rightHeight = height(root.right);
            int self = leftHeight + rightHeight + 1;
            return Math.max(self, Math.max(leftDiam, rightDiam));

        }

        //approach - 2 Optimized version
        static class Info {

            int Diam;
            int height;

            Info(int Diam, int height) {
                this.Diam = Diam;
                this.height = height;
            }
        }

        public static Info diameter2(Node root) {
            if (root == null) {
                return new Info(0, 0);
            }
            Info leftInfo = diameter2(root.left);
            Info rightInfo = diameter2(root.right);
            int finalDiam = Math.max(Math.max(leftInfo.Diam, rightInfo.Diam), leftInfo.height + rightInfo.height + 1);
            int finalHeight = Math.max(leftInfo.height, rightInfo.height) + 1;
            return new Info(finalDiam, finalHeight);
        }

        public static boolean isSubtree(Node root, Node subRoot) {
            if (root == null) {
                return false;
            }

            if (root.data == subRoot.data) {
                if (isIdentical(root, subRoot)) {
                    return true;
                }
            }

            return isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot);

        }

        public static boolean isIdentical(Node node, Node subRoot) {
            if (node == null && subRoot == null) {
                return true;
            } else if (node == null || subRoot == null || node.data != subRoot.data) {
                return false;
            }
            return isIdentical(node.left, subRoot.left) && isIdentical(node.right, subRoot.right);

        }

        static class Info1 {

            Node node;
            int hd;

            public Info1(Node node, int hd) {
                this.node = node;
                this.hd = hd;
            }

        }

        public static void topView(Node root) {
            //LevelOrder
            Queue<Info1> q = new LinkedList<>();
            HashMap<Integer, Node> map = new HashMap<>();
            int min = 0, max = 0;
            q.add(new Info1(root, 0));
            while (!q.isEmpty()) {

                Info1 curr = q.poll();
                if (!map.containsKey(curr.hd)) {
                    map.put(curr.hd, curr.node);
                }
                if (curr.node.left != null) {
                    q.add(new Info1(curr.node.left, curr.hd - 1));
                    min = Math.min(min, curr.hd - 1);
                }
                if (curr.node.right != null) {
                    q.add(new Info1(curr.node.right, curr.hd + 1));
                    max = Math.max(max, curr.hd + 1);
                }

            }
            for (int i = min; i <= max; i++) {
                System.out.println(map.get(i).data + " ");
            }
            System.out.println();

        }
        //helper function for lca
        public static boolean getPath(Node root,int n, ArrayList<Node> path){
            if(root==null){
                return false;
            }
             path.add(root);
             if(root.data==n){
                return true;
             }
             boolean foundLeft=getPath(root.left, n, path);
             boolean foundRight=getPath(root.right, n, path);
             if(foundLeft||foundRight){
                 return true;
            }
            path.remove(path.size()-1);
                return false;
                   } 
        public static Node lowestCommonAncestor(Node root,int n1, int n2){ //O(n)
            ArrayList<Node> path1=new ArrayList<>();
            ArrayList<Node> path2=new ArrayList<>();
             getPath(root,n1,path1);
             getPath(root,n2,path2);
             
            //last common ancestor
           int i=0;
            for (; i<path1.size() && i<path2.size();i++) {
                 if(path1.get(i)!=path2.get(i)){
                    break;
                 }
            }
            Node lca=path1.get(i-1);
            //last equal node 
            return lca;
        }
        public static Node lca2(Node root,int n1,int n2){ //optimized
          
        
             if (root==null||root.data==n1||root.data==n2) {
                return root;
             }
            Node leftLca=  lca2(root.left, n1, n2);
            Node rightLca= lca2(root.right, n1, n2);

            // leftLca==val rightLca=null
            if (rightLca==null) {
                return leftLca;
            }
            // leftLca==null rightLca=val
            if (leftLca==null) {
                return rightLca;
            }
             return root;
            }
            public static int minDist(Node root,int n1,int n2){
              Node lca=lca2(root, n1, n2);
              int dist1=lcaDist(lca,n1);
              int dist2=lcaDist(lca,n1);
              return dist1+dist2;
    
            }
        public static int lcaDist(Node root,int n){
         if (root==null) {
            return -1;
         }
         if (root.data==n) {
            return 0;
         }
         int leftDist=lcaDist(root.left,n);
         int rightDist=lcaDist(root.right,n);
         if (leftDist==-1&&rightDist==-1) {
            return -1;
         }
         else if(leftDist==-1){
            return rightDist+1;
         }
         else{
            return leftDist+1;
         }

        }
        public static int kthAncestor(Node root,int k,int n){
         if (root==null) {
            return -1;
         }
         if (root.data==n) {
            return 0;
         }
         int leftDist=kthAncestor(root.left,k, n);
         int rightDist=kthAncestor(root.right,k, n);
         if (leftDist==-1&&rightDist==-1) {
            return -1;
         }
       int max=Math.max(leftDist, rightDist);
          if (max+1==k) {
            System.out.println(root.data);
          }
        return max+1;
        }
        public static int transform(Node root){
         if (root==null) {
            return 0;
         }
        int leftchild= transform(root.left);
        int rightchild= transform(root.right);
        
        int data=root.data;
        int newLeft=root.left==null?0:root.left.data;
        int newRight=root.right==null?0:root.left.data;
         root.data=newLeft+leftchild+newRight+rightchild;
          return data;        
        }
      
    }

    @SuppressWarnings("static-access")
    public static void main(String[] args) {
        // Example tree:      1
        //                  /   \
        //                 2     3
        //                / \   / \
        //               4  5  6  7
        int nodes[] = {1, 2, 4, -1, -1, 5, -1, -1, 3, 6, -1, -1, 7, -1, -1};
        // Example subtree:   2
        //                   / \
        //                  4   5
        int nodes2[] = {2, 4, -1, -1, 5, -1, -1};
        BinaryTree tree = new BinaryTree();
        Node root = tree.buildTree(nodes);
        Node subRoot = tree.buildTree(nodes2);
        System.out.println("PreOrder");
        tree.preorder(root);
        System.out.println();
        System.out.println("Inorder");
        tree.inorder(root);
        System.out.println();
        System.out.println("Postorder");
        tree.postorder(root);
        System.out.println();
        System.out.println("levelOrder");
        tree.levelOrder(root);
        System.out.println("levelOrder easy way");
        tree.levelOrder2(root);
        System.out.println("Height of the tree");
        System.out.println(tree.height(root));
        System.out.println("Count of Nodes");
        System.out.println(tree.count(root));
        System.out.println("Sum of Nodes");
        System.out.println(tree.sum(root));
        System.out.println("Diameter of Nodes (No. of nodes in the longest path b/w 2 leafes)");
        System.out.println(tree.diameter(root));
        System.out.println("Diameter of Nodes (No. of nodes in the longest path b/w 2 leafes) Optimized Verion");
        System.out.println(tree.diameter2(root).Diam);
        System.out.println("Subroot of another Tree");
        System.out.println(tree.isSubtree(root, subRoot));
        System.out.println("Top View of a Tree");
        tree.topView(root);
        System.out.println("Kth level of tree");
        tree.Kthlevel(root,3);
        System.out.println("Kth level of tree Recursively");
        tree.KthlevelRecusrive(root,1,2);
        System.out.println();
        System.out.println("Lowest Common Ancestor of 2 nodes");
        System.out.println(tree.lowestCommonAncestor(root,4,5).data);
        System.out.println("Lowest Common Ancestor of 2 nodes Optimized");
        System.out.println(tree.lca2(root,4,7).data);
        System.out.println("Min distance of 2 given nodes");
        System.out.println(tree.minDist(root,4,6));
        System.out.println("Kth ancestor of a node");
        tree.kthAncestor(root,1,6);
        System.out.println("Sum tree - Transform");  //root data = all left child + right child
        tree.transform(root);
        tree.preorder(root);



    }
}
