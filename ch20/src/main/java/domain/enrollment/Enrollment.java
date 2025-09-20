
package domain.enrollment;

import domain.lecture.Lecture;
import domain.user.User;

import java.io.Serializable;

public class Enrollment implements Serializable {
    private Long id;
    private User user;
    private Lecture lecture;

    public Enrollment(User user, Lecture lecture) {
        this.user = user;
        this.lecture = lecture;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public Lecture getLecture() {
        return lecture;
    }

    @Override
    public String toString() {
        return "Enrollment{" +
                "id=" + id +
                ", user=" + user +
                ", lecture=" + lecture +
                '}';
    }
}