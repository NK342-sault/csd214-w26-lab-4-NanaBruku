#!/bin/bash

# Ensure we are in the correct directory/branch
# git checkout step_04-services-repositories-and-ioc

IOC_DIR="src/main/java/csd214/bookstore/ioc"

echo "Creating distinct Repository classes..."

# ---------------------------------------------------------
# 1. Create H2Repository (Specific Implementation)
# ---------------------------------------------------------
# This class specifically loads the 'h2-pu' configuration.
cat <<EOF > "$IOC_DIR/H2Repository.java"
package csd214.bookstore.ioc;

import jakarta.persistence.Persistence;

/**
 * A concrete Repository implementation specifically for H2.
 * It hardcodes the persistence unit name "h2-pu".
 */
public class H2Repository extends JpaRepository {

    public H2Repository() {
        // We call the parent constructor, injecting the H2-specific factory
        super(Persistence.createEntityManagerFactory("h2-pu"), "H2 (Distinct Class)");
    }

    // You could add H2-specific methods here if needed
}
EOF

# ---------------------------------------------------------
# 2. Create MySqlRepository (Specific Implementation)
# ---------------------------------------------------------
# This class specifically loads the 'mysql-pu' configuration.
cat <<EOF > "$IOC_DIR/MySqlRepository.java"
package csd214.bookstore.ioc;

import jakarta.persistence.Persistence;

/**
 * A concrete Repository implementation specifically for MySQL.
 * It hardcodes the persistence unit name "mysql-pu".
 */
public class MySqlRepository extends JpaRepository {

    public MySqlRepository() {
        // We call the parent constructor, injecting the MySQL-specific factory
        super(Persistence.createEntityManagerFactory("mysql-pu"), "MySQL (Distinct Class)");
    }

    // You could add MySQL-specific optimizations here if needed
}
EOF

# ---------------------------------------------------------
# 3. Update IoCApp to show all options
# ---------------------------------------------------------
cat <<EOF > "$IOC_DIR/IoCApp.java"
package csd214.bookstore.ioc;

import jakarta.persistence.Persistence;
import java.util.Scanner;

public class IoCApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Expanded Inversion of Control Demo ===");
        System.out.println("Select your Repository Implementation:");
        System.out.println("1. In-Memory (Java List)");
        System.out.println("2. Generic JPA Repo -> Injected with H2 Config");
        System.out.println("3. Generic JPA Repo -> Injected with MySQL Config");
        System.out.println("4. H2Repository (Distinct Class)");
        System.out.println("5. MySqlRepository (Distinct Class)");
        System.out.print("Choice: ");

        int choice = 0;
        try { choice = Integer.parseInt(scanner.nextLine()); } catch(Exception e) {}

        IRepository repository;

        // --- WIRING PHASE ---
        switch (choice) {
            case 1:
                repository = new InMemoryRepository();
                break;
            case 2:
                // Generic approach: We decide the config here in Main
                repository = new JpaRepository(Persistence.createEntityManagerFactory("h2-pu"), "H2 (Generic)");
                break;
            case 3:
                // Generic approach: We decide the config here in Main
                repository = new JpaRepository(Persistence.createEntityManagerFactory("mysql-pu"), "MySQL (Generic)");
                break;
            case 4:
                // Specific approach: The class itself decides the config
                repository = new H2Repository();
                break;
            case 5:
                // Specific approach: The class itself decides the config
                repository = new MySqlRepository();
                break;
            default:
                System.out.println("Invalid choice. Defaulting to In-Memory.");
                repository = new InMemoryRepository();
        }

        // --- INJECTION PHASE ---
        // The Service doesn't care if it's Generic, Specific, H2, or MySQL.
        // It just wants an IRepository.
        BookstoreService service = new BookstoreService(repository);

        // --- EXECUTION PHASE ---
        service.addBasicInventory();
        service.listInventory();

        service.performSale(1L);
        service.listInventory();

        System.exit(0);
    }
}
EOF

echo "Specific repositories created and IoCApp updated."