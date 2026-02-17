package uberEats.services;


import lombok.AllArgsConstructor;
import uberEats.dao.AssignmentDAO;
import uberEats.dao.AssignmentStrategy;
import uberEats.dao.DriverDAO;
import uberEats.models.Assignment;
import uberEats.models.Driver;
import uberEats.models.Order;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@AllArgsConstructor
public class AssignmentService {

    private final AssignmentStrategy assignmentStrategy;

    private final AssignmentDAO assignmentDAO;

    private final DriverDAO driverDAO;

    private final OrderService orderService;

    public void assignOrderToDriver(String orderId) {
        Order order = orderService.getOrderById(orderId);
        List<Driver> availableDrivers = driverDAO.findAvailableDrivers();
        Optional<Driver> selectedDriver = assignmentStrategy.findPartner(order, availableDrivers);
        selectedDriver.ifPresent(driver -> assignmentDAO.save(Assignment.builder()
                        .assignedAt(LocalDateTime.now())
                        .driverId(driver.getId())
                        .orderId(orderId)
                        .status("ASSIGNED")
                .build()));
    }

    public void updateAssignmentStatus(String assignmentId, String status) {
        assignmentDAO.updateStatus(assignmentId, status);
    }

    public void viewDriversWorkHistory() {
        System.out.println("\n--- Driver Work History Report ---");
        // Fetch all drivers from the DAO
        List<Driver> allDrivers = driverDAO.findAll();

        for (Driver driver : allDrivers) {
            // Fetch all assignments linked to this driver
            List<Assignment> history = assignmentDAO.findByDriverId(driver.getId());

            System.out.print("Driver: " + driver.getName() + " [" + driver.getId() + "] -> {");

            String orderIds = history.stream()
                    .map(Assignment::getOrderId)
                    .reduce((a, b) -> a + ", " + b)
                    .orElse("No history");

            System.out.println(orderIds + "}");
        }
    }

}
