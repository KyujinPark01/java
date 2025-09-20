package persistence.storage;

import domain.user.User;

import java.util.List;

public interface UserStorage {
    void saveUsers(List<User> users);
    List<User> loadUsers();
}