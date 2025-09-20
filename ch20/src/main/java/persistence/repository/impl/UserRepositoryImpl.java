
package persistence.repository.impl;

import domain.user.User;
import persistence.repository.UserRepository;
import persistence.storage.UserStorage;

import java.util.ArrayList;
import java.util.List;

public class UserRepositoryImpl implements UserRepository {
    public static int sequence = 0;
    private List<User> users;
    private final UserStorage userStorage;

    public UserRepositoryImpl(UserStorage userStorage) {
        this.userStorage = userStorage;
        this.users = userStorage.loadUsers();
    }

    @Override
    public void save(User SaveUser) {
        sequence++;
        SaveUser.setId(sequence);
        users.add(SaveUser);
        userStorage.saveUsers(users);

    }

    @Override
    public void update(User updateuser) {
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getId() == updateuser.getId()) {
                users.set(i, updateuser);
                userStorage.saveUsers(users);
                break;
            }
        }
    }

    @Override
    public List<User> findAll() {
        return users;
    }

    @Override
    public User findByEmail(String email) {
        return users.stream().filter(user -> user.getEmail().equals(email)).findFirst().orElse(null);
    }


}