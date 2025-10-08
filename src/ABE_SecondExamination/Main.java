
package ABE_SecondExamination;

import java.util.Scanner;

        public class Main {
        public static void main(String[] args) {
            
        
            Scanner sc = new Scanner(System.in);
            BinarySearchTree bst = new BinarySearchTree();

            System.out.println(" ======  Enter a passage ====== ");
            String passage = sc.nextLine();

            
            
            //Remove punctuation//make lowercase
            passage = passage.replaceAll("[.,?!]", "").toLowerCase();
            //Split into words
            String[] words = passage.split("\\s+");

            
            
            //Insert words into bst
            for (int i = 0; i < words.length; i++) {
            String word = words[i];
            bst.insert(word);
            }

        
        
                 //Display
                 System.out.println("\n\n[PreOrder]:");
                 bst.preOrder();
                 System.out.println();

                 System.out.println("[InOrder]:");
                 bst.inOrder();
                 System.out.println();

                 System.out.println("[PostOrder]:");
                 bst.postOrder();
                 System.out.println();
                 
                 
           }//main class 
        }// public class

