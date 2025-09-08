package com.learnwithme;

public class Main {
    public static void main(String[] args) {

        // Binary Tree

        // 1. Branch sum

        // Example tree:
        //            1
        //        /       \
        //      2          3
        //    /    \     /  \
        //   4      5   6    7
        //  / \    /
        // 8   9  10

        BranchSum.BinaryTree root = new BranchSum.BinaryTree(1);
        root.left = new BranchSum.BinaryTree(2);
        root.right = new BranchSum.BinaryTree(3);
        root.left.left = new BranchSum.BinaryTree(4);
        root.left.right = new BranchSum.BinaryTree(5);
        root.left.left.left = new BranchSum.BinaryTree(8);
        root.left.left.right = new BranchSum.BinaryTree(9);
        root.right.left = new BranchSum.BinaryTree(6);
        root.right.right = new BranchSum.BinaryTree(7);
        root.left.right.left = new BranchSum.BinaryTree(10);

        // Check result
        System.out.println("Result: " + BranchSum.branchSums(root));
    }
}