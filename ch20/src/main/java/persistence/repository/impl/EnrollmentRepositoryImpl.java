
package persistence.repository.impl;

import domain.enrollment.Enrollment;
import domain.user.User;
import persistence.repository.EnrollmentRepository;
import persistence.storage.EnrollmentStorage;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class EnrollmentRepositoryImpl implements EnrollmentRepository {
    private static long SEQUENCE = 0;
    private final List<Enrollment> enrollments;
    private final EnrollmentStorage enrollmentStorage;

    public EnrollmentRepositoryImpl(EnrollmentStorage enrollmentStorage) {
        this.enrollmentStorage = enrollmentStorage;
        this.enrollments = enrollmentStorage.loadEnrollments();
    }

    @Override
    public void save(Enrollment enrollment) {
        SEQUENCE++;
        enrollment.setId(SEQUENCE);
        enrollments.add(enrollment);
        enrollmentStorage.saveEnrollments(enrollments);
    }

    public List<Enrollment> findByUserEmail(String email) {
        List<Enrollment> result = new ArrayList<>();
        for (Enrollment e : enrollments) {
            if (e.getUser().getEmail().equals(email)) {
                result.add(e);
            }
        }
        return result;
    }

    public void delete(String email) {
        enrollments.removeIf(e -> e.getUser().getEmail().equals(email));
        enrollmentStorage.saveEnrollments(enrollments);


    }

}

