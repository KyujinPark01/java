
package service;

import domain.enrollment.Enrollment;
import domain.lecture.Lecture;
import domain.user.User;
import global.ErrorMessage;
import global.exception.DuplicateEnrollmentException;
import global.exception.EnrollmentDeleteNotFoundException;
import global.exception.LectureFullException;
import persistence.repository.EnrollmentRepository;
import persistence.repository.LectureRepository;
import persistence.repository.UserRepository;

import java.util.List;
import java.util.Optional;

public class EnrollmentService {
    public final EnrollmentRepository enrollmentRepository;

    public EnrollmentService(EnrollmentRepository enrollmentRepository) {

        this.enrollmentRepository = enrollmentRepository;
    }

    //수강신청
    public void ApplicationForClass(User user, Lecture lecture) {
        if (lecture.isFull()) {
            throw new LectureFullException(ErrorMessage.LECTURE_FULL);
        }
        List<Enrollment> userEnrollments = enrollmentRepository.findByUserEmail(user.getEmail());
        for (Enrollment e : userEnrollments) {
            if (e.getLecture().getId() == lecture.getId()) {
                throw new DuplicateEnrollmentException(ErrorMessage.DUPLICATE_ENROLLMENT);
            }
        }

        Enrollment enrollment = new Enrollment(user, lecture);
        enrollmentRepository.save(enrollment);
    }

    //수강내역 조회
    public List<Enrollment> findUserEnrollment(String userEmail) {
        return enrollmentRepository.findByUserEmail(userEmail);
    }

    //수강신청 취소
    public void deleteEnrollments(String email) {
        List<Enrollment> deleteEnrollments = enrollmentRepository.findByUserEmail(email);
        if (deleteEnrollments.isEmpty()) {
            throw new EnrollmentDeleteNotFoundException(ErrorMessage.ENROLLMENT_DELETE_NOT_FOUND);
        }
        for (Enrollment deleteEnrollment : deleteEnrollments) {
            if (deleteEnrollment.getUser().getEmail().equals(email)) {
                deleteEnrollment.getLecture().decrease();
                enrollmentRepository.delete(email);
                break;
            }
        }

    }

}