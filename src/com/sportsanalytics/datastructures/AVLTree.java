package com.sportsanalytics.datastructures;

import com.sportsanalytics.model.Athlete;
import java.util.ArrayList;
import java.util.List;

/**
 * Custom AVL Tree implementation to maintain a balanced database of Athletes sorted by ID.
 */
public class AVLTree {

    private static class Node {
        Athlete athlete;
        Node left, right;
        int height;

        Node(Athlete athlete) {
            this.athlete = athlete;
            this.height = 1;
        }
    }

    private Node root;

    public AVLTree() {
        this.root = null;
    }

    private int height(Node n) {
        return n == null ? 0 : n.height;
    }

    private int getBalance(Node n) {
        return n == null ? 0 : height(n.left) - height(n.right);
    }

    private Node rightRotate(Node y) {
        Node x = y.left;
        Node T2 = x.right;

        // Perform rotation
        x.right = y;
        y.left = T2;

        // Update heights
        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;

        // Return new root
        return x;
    }

    private Node leftRotate(Node x) {
        Node y = x.right;
        Node T2 = y.left;

        // Perform rotation
        y.left = x;
        x.right = T2;

        // Update heights
        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;

        // Return new root
        return y;
    }

    /**
     * Inserts an Athlete into the AVL Tree and balances it.
     */
    public void insert(Athlete athlete) {
        if (athlete == null) return;
        root = insertRec(root, athlete);
    }

    private Node insertRec(Node node, Athlete athlete) {
        // 1. Perform normal BST insertion
        if (node == null) {
            return new Node(athlete);
        }

        if (athlete.getId() < node.athlete.getId()) {
            node.left = insertRec(node.left, athlete);
        } else if (athlete.getId() > node.athlete.getId()) {
            node.right = insertRec(node.right, athlete);
        } else {
            // Overwrite existing athlete record if ID matches
            node.athlete = athlete;
            return node;
        }

        // 2. Update height of this ancestor node
        node.height = 1 + Math.max(height(node.left), height(node.right));

        // 3. Get the balance factor to check if it became unbalanced
        int balance = getBalance(node);

        // If node becomes unbalanced, there are 4 cases:

        // Left Left Case
        if (balance > 1 && athlete.getId() < node.left.athlete.getId()) {
            return rightRotate(node);
        }

        // Right Right Case
        if (balance < -1 && athlete.getId() > node.right.athlete.getId()) {
            return leftRotate(node);
        }

        // Left Right Case
        if (balance > 1 && athlete.getId() > node.left.athlete.getId()) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        // Right Left Case
        if (balance < -1 && athlete.getId() < node.right.athlete.getId()) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    /**
     * Deletes an Athlete by ID and balances the AVL Tree.
     */
    public void delete(int id) {
        root = deleteRec(root, id);
    }

    private Node deleteRec(Node root, int id) {
        // 1. Perform standard BST delete
        if (root == null) return null;

        if (id < root.athlete.getId()) {
            root.left = deleteRec(root.left, id);
        } else if (id > root.athlete.getId()) {
            root.right = deleteRec(root.right, id);
        } else {
            // Node with only one child or no child
            if (root.left == null || root.right == null) {
                Node temp = root.left != null ? root.left : root.right;

                if (temp == null) {
                    temp = root;
                    root = null;
                } else {
                    root = temp; // Copy the contents of the non-empty child
                }
            } else {
                // Node with two children: Get the inorder successor
                Node temp = minValueNode(root.right);

                // Copy successor's data to this node
                root.athlete = temp.athlete;

                // Delete the successor
                root.right = deleteRec(root.right, temp.athlete.getId());
            }
        }

        if (root == null) return null;

        // 2. Update height of the current node
        root.height = Math.max(height(root.left), height(root.right)) + 1;

        // 3. Get the balance factor
        int balance = getBalance(root);

        // Balance checking:

        // Left Left Case
        if (balance > 1 && getBalance(root.left) >= 0) {
            return rightRotate(root);
        }

        // Left Right Case
        if (balance > 1 && getBalance(root.left) < 0) {
            root.left = leftRotate(root.left);
            return rightRotate(root);
        }

        // Right Right Case
        if (balance < -1 && getBalance(root.right) <= 0) {
            return leftRotate(root);
        }

        // Right Left Case
        if (balance < -1 && getBalance(root.right) > 0) {
            root.right = rightRotate(root.right);
            return leftRotate(root);
        }

        return root;
    }

    private Node minValueNode(Node node) {
        Node current = node;
        while (current.left != null) {
            current = current.left;
        }
        return current;
    }

    /**
     * Searches for an Athlete by ID.
     */
    public Athlete search(int id) {
        Node node = searchRec(root, id);
        return node != null ? node.athlete : null;
    }

    private Node searchRec(Node root, int id) {
        if (root == null || root.athlete.getId() == id) {
            return root;
        }

        if (id < root.athlete.getId()) {
            return searchRec(root.left, id);
        }
        return searchRec(root.right, id);
    }

    /**
     * Returns an in-order traversal of athletes in the AVL Tree.
     */
    public List<Athlete> inorderTraversal() {
        List<Athlete> list = new ArrayList<>();
        inorderRec(root, list);
        return list;
    }

    private void inorderRec(Node node, List<Athlete> list) {
        if (node != null) {
            inorderRec(node.left, list);
            list.add(node.athlete);
            inorderRec(node.right, list);
        }
    }
}
