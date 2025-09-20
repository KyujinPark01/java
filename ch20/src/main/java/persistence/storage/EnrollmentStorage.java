package persistence.storage;

import domain.enrollment.Enrollment;
import domain.user.User;

import java.util.List;

public interface EnrollmentStorage {
    void saveEnrollments(List<Enrollment> enrollments);
    List<Enrollment> loadEnrollments();
}