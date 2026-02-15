package com.gildedrose;

import com.gildedrose.auction.AuctionInputBoundary;
import com.gildedrose.auction.AuctionInteractor;
import com.gildedrose.inventory.FileItemsGateway;
import com.gildedrose.inventory.InventoryInputBoundary;
import com.gildedrose.inventory.InventoryInteractor;
import com.gildedrose.inventory.ItemGateway;
import com.gildedrose.sales.*;
import com.gildedrose.sales.communication.ConsoleNotificationGateway;
import com.gildedrose.sales.communication.NotificationGateway;

import java.util.Scanner;

public class ConsoleController {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        BalanceGateway balanceGateway = new InMemoryBalanceGateway();
        ConsoleView view = new ConsoleView();
        ItemGateway itemGateway = new FileItemsGateway();
        NotificationGateway notificationGateway = new ConsoleNotificationGateway();

        InventoryInputBoundary inventory = new InventoryInteractor(
                view, itemGateway, balanceGateway
        );

        SalesInputBoundary sales = new ShopInteractor(
                view, itemGateway, balanceGateway, notificationGateway
        );

        AuctionInputBoundary auction = new AuctionInteractor(
                itemGateway, balanceGateway, notificationGateway
        );

        runApplication(inventory, sales, auction);
    }

    private static void runApplication(InventoryInputBoundary inventory,
                                       SalesInputBoundary sales,
                                       AuctionInputBoundary auction) {

        boolean running = true;

        while (running) {
            showMenu();
            String input = scanner.nextLine();

            switch (input) {
                case "1":
                    inventory.displayInventory();
                    break;

                case "2":
                    sales.displayBalance();
                    break;

                case "3":
                    updateInventory(inventory, sales);
                    break;

                case "4":
                    sellItem(sales);
                    break;

                case "5":
                    startAuction(auction);
                    break;

                case "6":
                    placeBid(auction);
                    break;

                case "7":
                    running = false;
                    break;

                default:
                    System.out.println("Option invalide.");
            }
        }

        System.out.println("Au revoir !");
    }

    private static void sellItem(SalesInputBoundary sales) {
        try {
            System.out.print("Type de l'article : ");
            String type = scanner.nextLine();

            int quality = readInt("Qualité : ");

            SellItemRequest request = new SellItemRequest(type, quality);
            sales.sellItem(request);

        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }

    private static void startAuction(AuctionInputBoundary auction) {
        try {
            System.out.print("Type de l'article : ");
            String type = scanner.nextLine();

            int quality = readInt("Qualité : ");
            float price = readFloat("Prix de départ : ");

            auction.startAuction(type, quality, price);
            System.out.println("Enchère démarrée.");

        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }

    private static void placeBid(AuctionInputBoundary auction) {
        try {
            System.out.print("Type de l'article : ");
            String type = scanner.nextLine();

            int quality = readInt("Qualité : ");
            float amount = readFloat("Votre offre : ");

            auction.placeBid(type, quality, amount);
            System.out.println("Offre envoyée.");

        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }

    private static void updateInventory(InventoryInputBoundary inventory,
                                        SalesInputBoundary sales) {
        inventory.updateInventory();
        System.out.println("Une journée a passé.");
        sales.displayBalance();
    }

    private static int readInt(String message) {
        while (true) {
            try {
                System.out.print(message);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Veuillez entrer un nombre valide.");
            }
        }
    }

    private static float readFloat(String message) {
        while (true) {
            try {
                System.out.print(message);
                return Float.parseFloat(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Veuillez entrer un nombre valide.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("\n=== Magasin ===");
        System.out.println("1. Afficher les articles");
        System.out.println("2. Afficher le solde");
        System.out.println("3. Passer un jour");
        System.out.println("4. Vendre un article");
        System.out.println("5. Démarrer une enchère");
        System.out.println("6. Enchérir");
        System.out.println("7. Quitter");
        System.out.print("Choisissez une option : ");
    }
}
