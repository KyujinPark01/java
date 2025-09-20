
package persistence.repository;

import domain.enrollment.Enrollment;
import domain.user.User;

import java.util.List;
import java.util.Optional;

public interface EnrollmentRepository {
    void save(Enrollment enrollment);

    List<Enrollment> findByUserEmail(String email);

    void delete(String email);

}