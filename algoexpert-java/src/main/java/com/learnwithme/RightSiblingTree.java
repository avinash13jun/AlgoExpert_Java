package com.learnwithme;

public class RightSiblingTree {
    public static BinaryTree rightSiblingTree(BinaryTree root) {
        // Write your code here.
        return root;
    }

    public static class BinaryTree {
        int value;
        BinaryTree left = null;
        BinaryTree right = null;

        public BinaryTree(int value) {
            this.value = value;
        }
    }
}
