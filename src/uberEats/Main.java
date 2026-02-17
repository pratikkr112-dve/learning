package uberEats;

import uberEats.dao.*;
import uberEats.services.*;
import uberEats.models.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        // 1. Setup In-Memory DAOs (Repositories)
        OrderDAO orderDAO = new InMemoryOrderDAO();
        PaymentDAO paymentDAO = new InMemoryPaymentDAO();
        DriverDAO driverDAO = new InMemoryDriverDAO();
        AssignmentDAO assignmentDAO = new InMemoryAssignmentDAO();

        // 2. Setup Sub-Services
        OrderService orderService = new OrderService(orderDAO);
        PaymentService paymentService = new PaymentService(paymentDAO);

        // 3. Setup Strategy & Assignment Service
        // Using RandomAssignmentStrategy as per your requirement
        AssignmentStrategy strategy = new RandomAssignmentStrategy();

        // Ensure the constructor order matches: (Strategy, AssignmentDAO, DriverDAO, OrderService)
        AssignmentService assignmentService = new AssignmentService(
                strategy,
                assignmentDAO,
                driverDAO,
                orderService
        );

        // 4. Setup Factories & Facade
        NotificationFactory notificationFactory = new NotificationFactory();
        UberEatsService app = new UberEatsService(
                orderService,
                paymentService,
                assignmentService,
                notificationFactory
        );

        // 5. Seed Mock Data: Add a delivery partner at Kanpur station (CNB)
        driverDAO.save(Driver.builder()
                .id("D1")
                .name("Rahul")
                .isAvailable(true)
                .stationCode("CNB")
                .build());

        // 6. Test Case 1: Digital Payment (UPI)
        System.out.println("\n--- TESTING DIGITAL PAYMENT ---");
        List<FoodItem> biryaniOrder = List.of(
                FoodItem.builder().name("Biryani").price(300.0).build()
        );
        app.fulfillOrder("PNR123", "RES01", "CNB", biryaniOrder, 300.0, "UPI");

        // 7. Test Case 2: Cash on Delivery (COD)
        System.out.println("\n--- TESTING CASH ON DELIVERY ---");
        List<FoodItem> burgerOrder = List.of(
                FoodItem.builder().name("Burger").price(150.0).build()
        );
        app.fulfillOrder("PNR456", "RES02", "CNB", burgerOrder, 150.0, "COD");

        // 8. Output Final Report
        System.out.println("\n--- FINAL WORK HISTORY ---");
        assignmentService.viewDriversWorkHistory();
    }
}