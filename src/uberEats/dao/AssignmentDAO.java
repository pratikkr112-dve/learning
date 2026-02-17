package uberEats.dao;

import uberEats.models.Assignment;

import java.util.List;
import java.util.Optional;

public interface AssignmentDAO {

    Assignment save(Assignment assignment);

    Assignment findById(String id);

    List<Assignment> findByDriverId(String driverId);

    Optional<Assignment> findActiveAssignmentByOrder(String orderId);

    void updateStatus(String assignmentId, String status);
}
