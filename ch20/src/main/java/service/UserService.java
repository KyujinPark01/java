
package service;

import domain.user.User;
import global.ErrorMessage;
import global.exception.DuplicateUserException;
import global.exception.InvalidEmailException;
import global.exception.InvalidPasswordException;
import global.exception.LoginFailedException;
import persistence.repository.UserRepository;

import javax.swing.*;
import java.util.List;
import java.util.regex.Pattern;

public class UserService {
    private final UserRepository userRepository;
    private static final String EMAIL_REGEX = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
    private static final String PASSWORD_REGEX = ".*[!@#$%^&*(),.?\":{}|<>].*";
    private static final Pattern EMAIL_PATTERN = Pattern.compile(EMAIL_REGEX);
    private static final Pattern PASSWORD_PATTERN = Pattern.compile(PASSWORD_REGEX);
    private User loggedInUser;

    public UserService(UserRepository userRepository, User loggedInUser) {
        this.userRepository = userRepository;
        this.loggedInUser = loggedInUser;
    }

    //회원가입
    public void save(User user) {
        if (isDuplicateEmail(user.getEmail())) {
            throw new DuplicateUserException(ErrorMessage.DUPLICATE_USER);
        }
        if (!isInvalidEmail(user.getEmail())) {
            throw new InvalidEmailException(ErrorMessage.EMAIL_INVAlID);
        }
        if (!isInvalidPassword(user.getPassword())) {
            throw new InvalidEmailException(ErrorMessage.PASSWORD_INVAlID);
        }
        userRepository.save(user);
    }

    //로그인
    public void login(String email, String password) {
        List<User> users = userRepository.findAll();

        for (User u : users) {
            if (u.getEmail().equals(email) && u.getPassword().equals(password)) {
                loggedInUser = u;
                System.out.println("로그인 성공: " + u.getName());
                return;
            }
        }

        throw new LoginFailedException(ErrorMessage.LOGIN_FAILED);
    }

    //로그아웃
    public void logout() {
        if (loggedInUser == null) {
            System.out.println("로그인 상태가 아닙니다.");
            return;
        }
        System.out.println("로그아웃: " + loggedInUser.getName());
        loggedInUser = null;
    }

    // 내 정보 조회
    public User findMyInfo(String email) {
        if (loggedInUser == null) {
            System.out.println("로그인 상태가 아니므로 정보를 조회할 수 없습니다.");

        }
        if (!(userRepository.findByEmail(email) == loggedInUser)) {
            System.out.println("email이 틀립니다.");
        }

        return loggedInUser;
    }

    //회원 수정
    public void updateUser(User updateUser, String password) {
        User modifyUser = userRepository.findByEmail(updateUser.getEmail());
        if (loggedInUser == null) {
            System.out.println("로그인 상태가 아니므로 정보를 조회할 수 없습니다.");
            return;
        }
        if (!(updateUser.getPassword().equals(password))) {
            throw new InvalidPasswordException(ErrorMessage.PASSWORD_INVAlID);
        }

        userRepository.update(updateUser);

    }

    //이메일 중복 검사
    private boolean isDuplicateEmail(String email) {
        List<User> users = userRepository.findAll();
        for (User user : users) {
            if (user.getEmail().equals(email)) {
                return true;
            }
        }
        return false;
    }

    public boolean isLoggedIn() {
        return loggedInUser != null;
    }

    public User getLoggedInUser() {
        return loggedInUser;
    }

    // 이메일 형식 검사
    private boolean isInvalidEmail(String email) {
        return EMAIL_PATTERN.matcher(email).matches();
    }

    // 비밀번호 형식 검사
    private boolean isInvalidPassword(String Password) {
        return PASSWORD_PATTERN.matcher(Password).matches();
    }
}

//로그인
//회원 정보 조회
//이메일 찾기
