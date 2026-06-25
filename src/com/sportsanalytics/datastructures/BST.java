package com.sportsanalytics.datastructures;

import com.sportsanalytics.model.Athlete;
import java.util.ArrayList;
import java.util.List;

/**
 * Custom Binary Search Tree implementation to index and search Athletes by ID.
 */
public class BST {
    
    private static class Node {
        Athlete athlete;
        Node left, right;

        Node(Athlete athlete) {
            this.athlete = athlete;
            this.left = null;
            this.right = null;
        }
    }

    private Node root;

    public BST() {
        this.root = null;
    }

    /**
     * Inserts an Athlete into the BST.
     */
    public void insert(Athlete athlete) {
        if (athlete == null) return;
        root = insertRec(root, athlete);
    }

    private Node insertRec(Node root, Athlete athlete) {
        if (root == null) {
            return new Node(athlete);
        }

        if (athlete.getId() < root.athlete.getId()) {
            root.left = insertRec(root.left, athlete);
        } else if (athlete.getId() > root.athlete.getId()) {
            root.right = insertRec(root.right, athlete);
        }
        // If IDs are equal, we overwrite or do nothing (we assume IDs are unique)
        else {
            root.athlete = athlete;
        }
        return root;
    }

    /**
     * Searches for an Athlete by ID.
     */
    public Athlete search(int id) {
        Node result = searchRec(root, id);
        return result != null ? result.athlete : null;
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
     * Deletes an Athlete by ID.
     */
    public void delete(int id) {
        root = deleteRec(root, id);
    }

    private Node deleteRec(Node root, int id) {
        if (root == null) return null;

        if (id < root.athlete.getId()) {
            root.left = deleteRec(root.left, id);
        } else if (id > root.athlete.getId()) {
            root.right = deleteRec(root.right, id);
        } else {
            // Node with only one child or no child
            if (root.left == null) {
                return root.right;
            } else if (root.right == null) {
                return root.left;
            }

            // Node with two children: Get the inorder successor (smallest in the right subtree)
            root.athlete = minValue(root.right);

            // Delete the inorder successor
            root.right = deleteRec(root.right, root.athlete.getId());
        }
        return root;
    }

    private Athlete minValue(Node root) {
        Athlete minVal = root.athlete;
        while (root.left != null) {
            minVal = root.left.athlete;
            root = root.left;
        }
        return minVal;
    }

    /**
     * Returns an in-order traversal of athletes in the BST.
     */
    public List<Athlete> inorderTraversal() {
        List<Athlete> list = new ArrayList<>();
        inorderRec(root, list);
        return list;
    }

    private void inorderRec(Node root, List<Athlete> list) {
        if (root != null) {
            inorderRec(root.left, list);
            list.add(root.athlete);
            inorderRec(root.right, list);
        }
    }
}
