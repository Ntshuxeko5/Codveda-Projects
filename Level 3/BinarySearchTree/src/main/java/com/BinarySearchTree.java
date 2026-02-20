package com;

public class BinarySearchTree {

    TreeNode root;

    // INSERT
    public TreeNode insert(TreeNode root, int data) {

        if (root == null) {
            return new TreeNode(data);
        }

        if (data < root.data) {
            root.left = insert(root.left, data);
        }
        else if (data > root.data) {
            root.right = insert(root.right, data);
        }

        return root;
    }

    // SEARCH
    public boolean search(TreeNode root, int key) {

        if (root == null) {
            return false;
        }

        if (root.data == key) {
            return true;
        }

        if (key < root.data) {
            return search(root.left, key);
        }
        else {
            return search(root.right, key);
        }
    }

    // INORDER TRAVERSAL
    public void inorder(TreeNode root) {

        if (root != null) {
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }
    }

    // PREORDER TRAVERSAL
    public void preorder(TreeNode root) {

        if (root != null) {
            System.out.print(root.data + " ");
            preorder(root.left);
            preorder(root.right);
        }
    }

    // POSTORDER TRAVERSAL
    public void postorder(TreeNode root) {

        if (root != null) {
            postorder(root.left);
            postorder(root.right);
            System.out.print(root.data + " ");
        }
    }

    // DELETE NODE
    public TreeNode delete(TreeNode root, int key) {

        if (root == null) {
            return null;
        }

        if (key < root.data) {
            root.left = delete(root.left, key);
        }
        else if (key > root.data) {
            root.right = delete(root.right, key);
        }
        else {

            // Node with only one child or no child
            if (root.left == null) {
                return root.right;
            }
            else if (root.right == null) {
                return root.left;
            }

            // Node with two children
            root.data = findMin(root.right);
            root.right = delete(root.right, root.data);
        }

        return root;
    }

    private int findMin(TreeNode root) {

        int minValue = root.data;

        while (root.left != null) {
            root = root.left;
            minValue = root.data;
        }

        return minValue;
    }
}

