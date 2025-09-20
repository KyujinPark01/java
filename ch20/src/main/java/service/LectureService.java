package service;

import domain.lecture.Lecture;
import global.ErrorMessage;
import global.exception.LectureDeleteNotFoundException;
import global.exception.LectureNotFoundException;
import persistence.repository.LectureRepository;

public class LectureService {
    public final LectureRepository lectureRepository;

    public LectureService(LectureRepository lectureRepository) {
        this.lectureRepository = lectureRepository;
    }

    //강의 등록
    public void registerLecture(Lecture lecture){
        lectureRepository.save(lecture);
    }
    //강의 수정
    public void updateLecture(Lecture updateLecture, long id){
        Lecture lectures = lectureRepository.findById(id);
        if(!(id == updateLecture.getId())){
            throw new LectureNotFoundException(ErrorMessage.LECTURE_NOT_FOUND);
        }
        lectureRepository.update(updateLecture);
    }
    //강의 조회
    public void findAll(){
        System.out.println(lectureRepository.findAll());
    }
    //강의 삭제
    public void deleteLecture(long id){
        Lecture deleteLectures = lectureRepository.findById(id);
        if(deleteLectures == null){
            throw  new LectureDeleteNotFoundException(ErrorMessage.LECTURE_DELETE_NOT_FOUND);
        }
        lectureRepository.delete(id);

    }
}