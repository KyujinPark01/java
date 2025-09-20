package persistence.repository;

import domain.lecture.Lecture;

import java.util.List;

public interface LectureRepository {
    void save(Lecture saveLecture);
    void update(Lecture updatedLecture);
    List<Lecture> findAll();
    void delete(long id);
    Lecture findById(long id);
}