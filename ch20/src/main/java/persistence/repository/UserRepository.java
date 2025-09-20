package persistence.repository;

import domain.user.User;

import java.util.List;

public interface UserRepository {
    void save(User SaveUser);
    void update(User updateUser);
    List<User> findAll();
    User findByEmail(String email);
}