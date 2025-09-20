package persistence.storage;

import domain.lecture.Lecture;

import java.util.List;

public interface LectureStorage {
    void saveLectures(List<Lecture> lectures);
    List<Lecture> loadLectures();

}