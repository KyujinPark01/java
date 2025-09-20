package persistence.repository.impl;

import domain.lecture.Lecture;
import persistence.repository.LectureRepository;
import persistence.storage.LectureStorage;

import java.util.List;

public class LectureRepositoryImpl implements LectureRepository {
    private static int SEQUENCE = 0;
    private List<Lecture> lectures;
    private final LectureStorage lectureStorage;

    public LectureRepositoryImpl(LectureStorage lectureStorage) {
        this.lectureStorage = lectureStorage;
        this.lectures = lectureStorage.loadLectures();
    }

    @Override
    public void save(Lecture saveLecture) {
        SEQUENCE++;
        saveLecture.setId(SEQUENCE);
        lectures.add(saveLecture);
        lectureStorage.saveLectures(lectures);
    }

    @Override
    public void update(Lecture updatedLecture) {
        for (int i = 0; i < lectures.size(); i++) {
            if (lectures.get(i).getId() == updatedLecture.getId()) {
                lectures.set(i, updatedLecture);
                lectureStorage.saveLectures(lectures);
                break;
            }
        }
    }

    @Override
    public List<Lecture> findAll() {
        return lectures;
    }

    @Override
    public void delete(long id) {
        lectures.removeIf(lecture -> lecture.getId() == id);
        lectureStorage.saveLectures(lectures);
    }

    @Override
    public Lecture findById(long id) {
        return lectures.stream().filter(lecture -> lecture.getId() == id).findFirst().orElse(null);
    }


}