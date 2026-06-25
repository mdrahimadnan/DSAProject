package com.sportsanalytics.service;

import com.sportsanalytics.database.AthleteDAO;
import com.sportsanalytics.datastructures.AVLTree;
import com.sportsanalytics.datastructures.BST;
import com.sportsanalytics.model.Athlete;
import java.util.ArrayList;
import java.util.List;

/**
 * Service to manage Athlete records.
 * Keeps an in-memory list and synchronizes with custom BST and AVL tree indices.
 * Now also persists all changes to PostgreSQL via AthleteDAO.
 */
public class AthleteService {
    private List<Athlete> athletes;
    private BST bstIndex;
    private AVLTree avlIndex;
    private AthleteDAO athleteDAO;

    public AthleteService() {
        this.athletes = new ArrayList<>();
        this.bstIndex = new BST();
        this.avlIndex = new AVLTree();
    }

    /**
     * Initializes the DAO (must be called after DatabaseManager is ready).
     */
    public void initDAO() {
        this.athleteDAO = new AthleteDAO();
    }

    /**
     * Loads all athletes from the database into in-memory data structures (BST, AVL, list).
     */
    public void loadFromDatabase() {
        if (athleteDAO == null) return;
        List<Athlete> dbAthletes = athleteDAO.getAllAthletes();
        for (Athlete a : dbAthletes) {
            athletes.add(a);
            bstIndex.insert(a);
            avlIndex.insert(a);
        }
        System.out.println("[DB] Loaded " + dbAthletes.size() + " athletes from database into memory.");
    }

    /**
     * Creates a new Athlete profile and updates BST and AVL indices.
     */
    public boolean addAthlete(Athlete athlete) {
        if (athlete == null) return false;
        
        // Ensure ID uniqueness in memory
        if (searchBST(athlete.getId()) != null) {
            return false;
        }

        // Persist to database first. If database write fails, abort in-memory changes.
        if (athleteDAO != null) {
            boolean dbSuccess = athleteDAO.insertAthlete(athlete);
            if (!dbSuccess) {
                return false;
            }
        }

        athletes.add(athlete);
        bstIndex.insert(athlete);
        avlIndex.insert(athlete);

        return true;
    }

    /**
     * Updates an existing Athlete profile and updates BST and AVL indices.
     */
    public boolean updateAthlete(int id, String name, int age, String sport, double score, int wins, double salary, int[] performances) {
        Athlete athlete = searchAVL(id);
        if (athlete == null) {
            return false;
        }

        // Persist to database first using a temporary Athlete object
        if (athleteDAO != null) {
            Athlete temp = new Athlete(id, name, age, sport, score, wins, salary, performances);
            boolean dbSuccess = athleteDAO.updateAthlete(temp);
            if (!dbSuccess) {
                return false;
            }
        }

        athlete.setName(name);
        athlete.setAge(age);
        athlete.setSport(sport);
        athlete.setScore(score);
        athlete.setWins(wins);
        athlete.setSalary(salary);
        athlete.setPerformances(performances);

        // Update the indices by re-inserting (our trees overwrite duplicate keys)
        bstIndex.insert(athlete);
        avlIndex.insert(athlete);

        return true;
    }

    /**
     * Deletes an Athlete profile by ID.
     */
    public boolean deleteAthlete(int id) {
        Athlete athlete = searchAVL(id);
        if (athlete == null) {
            return false;
        }

        // Persist to database first. If database delete fails, abort in-memory changes.
        if (athleteDAO != null) {
            boolean dbSuccess = athleteDAO.deleteAthlete(id);
            if (!dbSuccess) {
                return false;
            }
        }

        athletes.remove(athlete);
        bstIndex.delete(id);
        avlIndex.delete(id);

        return true;
    }

    /**
     * Search using custom BST (Binary Search Tree).
     */
    public Athlete searchBST(int id) {
        return bstIndex.search(id);
    }

    /**
     * Search using custom AVL Tree.
     */
    public Athlete searchAVL(int id) {
        return avlIndex.search(id);
    }

    /**
     * Returns all athletes sorted by ID using AVL Tree traversal.
     */
    public List<Athlete> getAllAthletesSortedById() {
        return avlIndex.inorderTraversal();
    }

    public List<Athlete> getRawAthletesList() {
        return athletes;
    }
}
