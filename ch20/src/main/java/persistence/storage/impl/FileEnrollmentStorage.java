package persistence.storage.impl;

import domain.enrollment.Enrollment;
import domain.lecture.Lecture;
import persistence.storage.EnrollmentStorage;
import persistence.storage.LectureStorage;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileEnrollmentStorage implements EnrollmentStorage {
    private static final String FILE_PATH = "src/main/java/db/enrollmentDB.txt";

    @Override
    public void saveEnrollments(List<Enrollment> enrollments) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_PATH))) {
            oos.writeObject(enrollments);
        } catch (IOException e) {
            throw new RuntimeException("파일 저장 중 오류 발생",e);
        }
    }

    @Override
    public List<Enrollment> loadEnrollments() {
        File file = new File(FILE_PATH);
        if(!file.exists()) return new ArrayList<>();

        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (List<Enrollment>) ois.readObject();
        }catch (EOFException e) {
            System.out.println("강의 정보를 모두 로딩하였습니다.");
            return new ArrayList<>();
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException("파일 로딩 중 오류 발생",e);
        }
    }
}