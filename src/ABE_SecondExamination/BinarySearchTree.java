
package ABE_SecondExamination;

          public class BinarySearchTree {
              
               private Node root;

              //Insert word into tree
               public void insert(String word) {
               root = insertRecursive(root, word);
               }

              //Recursive insert
              private Node insertRecursive(Node root, String word) {
             
              if (root == null) {
              root = new Node(word);
              return root;
              }
    
              
             int compare = word.compareTo(root.word);
 
        
        
             if (compare < 0) {
             root.left = insertRecursive(root.left, word);
             } else if (compare > 0) {
             root.right = insertRecursive(root.right, word);
             }
             
             
             //Ignores duplicates fr
             return root;
             }

              
             //PreOrder Root ---> Left ---> Right
             public void preOrder() {
             preOrderRecursive(root);
             }

             private void preOrderRecursive(Node root) {
             if (root != null) {
                 
             System.out.println(root.word);
             preOrderRecursive(root.left);
             preOrderRecursive(root.right);
                }
             }

             //InOrder Left ---> Root ---> Right
             public void inOrder() {
             inOrderRecursive(root);
             }

                          
             
             private void inOrderRecursive(Node root) {
             if (root != null) {
                 
                 inOrderRecursive(root.left);
                 System.out.println(root.word);
                 inOrderRecursive(root.right);
                }
             }

             //PostOrder Left ---> Right ---> Root
             public void postOrder() {
             postOrderRecursive(root);
             }

             
             private void postOrderRecursive(Node root) {
             if (root != null) {
                 
                   postOrderRecursive(root.left);
                   postOrderRecursive(root.right);
                   System.out.println(root.word);
                   }
                }
             
}//public class
