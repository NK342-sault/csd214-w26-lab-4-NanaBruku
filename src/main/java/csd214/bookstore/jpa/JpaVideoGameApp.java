package csd214.bookstore.jpa;

import csd214.bookstore.entities.ActionGameEntity;
import csd214.bookstore.entities.RPGgameEntity;
import csd214.bookstore.entities.VideoGameEntity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.List;

public class JpaVideoGameApp {
    public static void main(String[] args) {
        // 1. Initialize the Engine
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("bookstore-pu");
        EntityManager em = emf.createEntityManager();

        try {
            // --- CREATE ---
            System.out.println("\n[Step 1] Creating new Video Games...");
            em.getTransaction().begin();

            // Create one of each concrete type
            ActionGameEntity halo = new ActionGameEntity("Halo", "Xbox", 59.99, true);
            RPGgameEntity witcher = new RPGgameEntity("The Witcher 3", "PC", 39.99, 100);

            em.persist(halo);
            em.persist(witcher);

            em.getTransaction().commit();
            System.out.println("Games saved successfully.");

            // --- READ (List All Video Games) ---
            listGames(em, "[Step 2] Current Video Game Inventory:");

            // --- UPDATE (Dirty Checking) ---
            System.out.println("\n[Step 3] Editing RPG Story Hours...");
            em.getTransaction().begin();

            // Find the RPG we just created by its generated ID
            RPGgameEntity gameToEdit = em.find(RPGgameEntity.class, witcher.getId());
            if (gameToEdit != null) {
                gameToEdit.setMainStoryHours(150); // Expanding the DLC content!
                // Dirty checking handles the update automatically on commit
            }

            em.getTransaction().commit();
            listGames(em, "[Step 4] After Story Hours Update:");

            // --- DELETE ---
            System.out.println("\n[Step 5] Deleting the Action Game...");
            em.getTransaction().begin();

            ActionGameEntity gameToDelete = em.find(ActionGameEntity.class, halo.getId());
            if (gameToDelete != null) {
                em.remove(gameToDelete);
            }

            em.getTransaction().commit();
            listGames(em, "[Step 6] Final Inventory (Only RPG should remain):");

        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }

    /**
     * Helper method to run a JPQL query.
     * Querying 'VideoGame' will return both ActionGame and RPGgame instances.
     */
    private static void listGames(EntityManager em, String header) {
        System.out.println("\n" + header);
        List<VideoGameEntity> games = em.createQuery("SELECT v FROM VideoGameEntity v", VideoGameEntity.class).getResultList();
        if (games.isEmpty()) {
            System.out.println("No games found in database.");
        } else {
            games.forEach(g -> System.out.println(" > " + g));
        }
    }
}