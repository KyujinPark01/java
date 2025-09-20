package global.exception;

public class LectureDeleteNotFoundException extends RuntimeException {
    public LectureDeleteNotFoundException(String message) {
        super(message);
    }
}
