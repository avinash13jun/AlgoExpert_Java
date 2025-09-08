package com.learnwithme;

import java.util.ArrayList;
import java.util.List;

public class BranchSum {
    public static class BinaryTree {
        int value;
        BinaryTree left;
        BinaryTree right;

        BinaryTree(int value) {
            this.value = value;
            this.left = null;
            this.right = null;
        }
    }

    public static List<Integer> branchSums(BinaryTree root) {
        ArrayList<Integer> result = new ArrayList<>();
        treeSums(root, 0, result);
        return result;
    }

    private static void treeSums(BinaryTree root, int sum, List<Integer> result) {
        if (root != null) {
            sum += root.value;
            if (root.left == null && root.right == null) {
                result.add(sum);
            } else {
                treeSums(root.left, sum, result);
                treeSums(root.right, sum, result);
            }
        }
    }
}
