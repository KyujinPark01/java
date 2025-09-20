
package domain.user;

public enum Role {
    STUDENT("학생"), ADMIN("관리자");

    String name;

    Role(String name) {
        this.name = name;
    }
}