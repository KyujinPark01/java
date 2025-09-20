
package domain.lecture;

import domain.user.User;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Lecture implements Serializable {
    private long id;
    private String classroom;
    private String name;
    private String major;
    private int capacity;
    private int enrolledCount;
    private LocalDateTime createdAt;

    public Lecture(String classroom, String name, String major, int capacity, LocalDateTime createdAt) {
        this.classroom = classroom;
        this.name = name;
        this.major = major;
        this.capacity = capacity;
        this.enrolledCount = 0;
        this.createdAt = createdAt;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getId() {
        return id;
    }

    public String getClassroom() {
        return classroom;
    }

    public String getName() {
        return name;
    }

    public String getMajor() {
        return major;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getEnrolledCount() {
        return enrolledCount;
    }

    public boolean isFull() {
        return enrolledCount >= capacity;
    }
    public void decrease(){
        enrolledCount--;
    }
    @Override
    public String toString() {
        return "Lecture{" +
                "id=" + id +
                ", classroom='" + classroom + '\'' +
                ", name='" + name + '\'' +
                ", major='" + major + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }
}