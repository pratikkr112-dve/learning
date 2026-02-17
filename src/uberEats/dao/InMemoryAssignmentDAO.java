package uberEats.dao;

import uberEats.models.Assignment;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class InMemoryAssignmentDAO implements AssignmentDAO {

    private final Map<String, Assignment> storage = new ConcurrentHashMap<>();

    @Override
    public Assignment save(Assignment assignment) {
        if (assignment.getId() == null) {
            assignment.setId(UUID.randomUUID().toString());
        }
        storage.put(assignment.getId(), assignment);
        return assignment;
    }

    @Override
    public Assignment findById(String id) {
        return storage.get(id);
    }

    @Override
    public List<Assignment> findByDriverId(String driverId) {
        return storage.values().stream()
                .filter(a -> a.getDriverId().equals(driverId))
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Assignment> findActiveAssignmentByOrder(String orderId) {
        return storage.values().stream()
                .filter(a -> a.getOrderId().equals(orderId))
                .filter(a -> !"REJECTED".equals(a.getStatus()))
                .findFirst();
    }

    @Override
    public void updateStatus(String assignmentId, String status) {
        Assignment assignment = storage.get(assignmentId);
        if (assignment != null) {
            assignment.setStatus(status);
            storage.put(assignmentId, assignment);
        }
    }
}