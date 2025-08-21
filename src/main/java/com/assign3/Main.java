package com.assign3;

import com.assign3.dao.HibernateUtil;
import com.assign3.dao.UserDAO;
import com.assign3.model.Product;
import com.assign3.model.User;
import com.assign3.service.ProductService;

import java.io.File;
import java.util.List;
import java.util.Properties;
import java.util.Scanner;

public class Main {

    private static void ensureDefaultAdmin(UserDAO userDAO) {
        if (userDAO.findByUsername("admin") == null) {
            userDAO.save(new User("admin", "admin123"));
            System.out.println("[INFO] Created default admin/admin123");
        }
    }

    public static void main(String[] args) {
        Properties props = new Properties();
        try {
            props.load(Main.class.getClassLoader().getResourceAsStream("app.properties"));
        } catch (Exception e) {
            System.err.println("[WARN] Could not load app.properties, using defaults");
        }

        ProductService service = new ProductService(props);
        UserDAO userDAO = new UserDAO();
        ensureDefaultAdmin(userDAO);

        Scanner sc = new Scanner(System.in);
        System.out.println("== Assignment 3 - Ecom Product Management (Console) ==");

        String user = null;
        while (true) {
            System.out.print("Username: ");
            String u = sc.nextLine().trim();
            System.out.print("Password: ");
            String p = sc.nextLine().trim();

            User found = userDAO.findByUsername(u);
            if (found != null && found.getPassword().equals(p)) {
                user = u;
                break;
            } else {
                System.out.println("[ERROR] Invalid credentials, try again.");
            }
        }

        System.out.println("[INFO] Logged in as " + user);

        boolean running = true;
        while (running) {
            System.out.println("\nMenu:");
            System.out.println("1) List products");
            System.out.println("2) Add product");
            System.out.println("3) Edit product");
            System.out.println("4) Delete product");
            System.out.println("5) Total uploaded image size");
            System.out.println("0) Exit");
            System.out.print("Choose: ");

            String choice = sc.nextLine().trim();
            try {
                switch (choice) {
                    case "1":
                        List<Product> list = service.listAll();
                        if (list.isEmpty()) {
                            System.out.println("(no products)");
                        } else {
                            list.forEach(System.out::println);
                        }
                        break;

                    case "2":
                        System.out.print("Title: ");
                        String title = sc.nextLine().trim();
                        System.out.print("Quantity: ");
                        int qty = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Size: ");
                        String size = sc.nextLine().trim();
                        System.out.print("Image file path (or blank to skip): ");
                        String path = sc.nextLine().trim();
                        File img = path.isEmpty() ? null : new File(path);
                        if (img != null && !img.exists()) {
                            System.out.println("[ERROR] File not found.");
                            break;
                        }
                        Product p = new Product();
                        p.setTitle(title);
                        p.setQuantity(qty);
                        p.setSize(size);
                        service.addOrUpdate(p, img);
                        System.out.println("[OK] Added: " + p);
                        break;

                    case "3":
                        System.out.print("Product ID to edit: ");
                        Long id = Long.parseLong(sc.nextLine().trim());
                        Product existing = service.find(id);
                        if (existing == null) {
                            System.out.println("[ERROR] Not found");
                            break;
                        }
                        System.out.print("New title (blank keep '" + existing.getTitle() + "'): ");
                        String nt = sc.nextLine().trim();
                        if (!nt.isEmpty()) existing.setTitle(nt);

                        System.out.print("New quantity (blank keep " + existing.getQuantity() + "): ");
                        String nq = sc.nextLine().trim();
                        if (!nq.isEmpty()) existing.setQuantity(Integer.parseInt(nq));

                        System.out.print("New size (blank keep '" + existing.getSize() + "'): ");
                        String ns = sc.nextLine().trim();
                        if (!ns.isEmpty()) existing.setSize(ns);

                        System.out.print("New image path (blank to keep): ");
                        String np = sc.nextLine().trim();
                        File newImg = np.isEmpty() ? null : new File(np);
                        if (newImg != null && !newImg.exists()) {
                            System.out.println("[ERROR] File not found.");
                            break;
                        }
                        service.addOrUpdate(existing, newImg);
                        System.out.println("[OK] Updated: " + existing);
                        break;

                    case "4":
                        System.out.print("Product ID to delete: ");
                        Long did = Long.parseLong(sc.nextLine().trim());
                        service.delete(did);
                        System.out.println("[OK] Deleted product " + did);
                        break;

                    case "5":
                        System.out.println("Total image bytes: " + service.totalBytes());
                        break;

                    case "0":
                        running = false;
                        break;

                    default:
                        System.out.println("Unknown option");
                }
            } catch (Exception ex) {
                System.out.println("[ERROR] " + ex.getMessage());
            }
        }

        System.out.println("Bye.");
        HibernateUtil.shutdown();
    }
}
