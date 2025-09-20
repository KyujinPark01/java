
package ui;

import domain.lecture.Lecture;
import domain.user.Role;
import domain.user.User;
import persistence.repository.EnrollmentRepository;
import persistence.repository.LectureRepository;
import persistence.repository.UserRepository;
import persistence.repository.impl.EnrollmentRepositoryImpl;
import persistence.repository.impl.LectureRepositoryImpl;
import persistence.repository.impl.UserRepositoryImpl;
import persistence.storage.impl.FileEnrollmentStorage;
import persistence.storage.impl.FileLectureStorage;
import persistence.storage.impl.FileUserStorage;
import service.EnrollmentService;
import service.LectureService;
import service.UserService;

import java.time.LocalDateTime;
import java.util.Scanner;

public class Application1 {
    private final UserService userService;
    private final LectureService lectureService;
    private final EnrollmentService enrollmentService;
    private final Scanner sc;

    public Application1() {
        UserRepository userRepository = new UserRepositoryImpl(new FileUserStorage());
        LectureRepository lectureRepository = new LectureRepositoryImpl(new FileLectureStorage());
        EnrollmentRepository enrollmentRepository = new EnrollmentRepositoryImpl(new FileEnrollmentStorage());
        this.lectureService = new LectureService(lectureRepository);
        this.enrollmentService = new EnrollmentService(enrollmentRepository);
        this.userService = new UserService(userRepository, null);
        this.sc = new Scanner(System.in);

    }

    public void run() {
        while (true) {
            try {
                if (!userService.isLoggedIn()) {
                    System.out.println("\n===== 수강신청 프로그램 (로그인 필요) =====");
                    System.out.println("1. 로그인");
                    System.out.println("2. 회원 가입");
                    System.out.println("9. 프로그램 종료");

                    System.out.print("메뉴 선택: ");
                    int choice = sc.nextInt();
                    sc.nextLine();

                    switch (choice) {
                        case 1 -> doLogin();        // userService.login(...) 호출
                        case 2 -> registerUser();   // userService.save(...)
                        case 9 -> {
                            System.out.println("종료");
                            return;
                        }
                        default -> System.out.println("잘못된 입력입니다.");
                    }
                } else {
                    User user = userService.getLoggedInUser();
                    System.out.println("\n===== 수강신청 프로그램 =====");
                    System.out.println("현재 사용자: " + user.getName() + " (" + user.getRole() + ")");
                    if (user.getRole() == Role.STUDENT) {
                        User user1 = userService.getLoggedInUser();
                        System.out.println("현재 사용자: " + user.getName());
                        System.out.println("1. 회원 정보 수정");
                        System.out.println("2. 내 정보 조회");
                        System.out.println("3. 강의 조회");
                        System.out.println("4. 수강 신청");
                        System.out.println("5. 수강 신청 내역 조회");
                        System.out.println("6. 수강 취소");
                        System.out.println("7. 로그아웃");
                        System.out.println("8.종료");

                        System.out.print("메뉴 선택: ");
                        int choice = sc.nextInt();
                        sc.nextLine();
                        switch (choice) {
                            case 1 -> modifyUserInfo();          // 회원 정보 수정
                            case 2 -> showMyInfo();              // 내 정보 조회
                            case 3 -> showAllLectures();         // 강의 조회
                            case 4 -> applyForLecture();         // 수강 신청
                            case 5 -> showMyEnrollments();       // 수강 신청 내역 조회
                            case 6 -> cancelEnrollment();        // 수강 취소
                            case 7 -> logout();
                            case 8 -> {
                                System.out.println("종료");
                                return;
                            }
                            default -> System.out.println("잘못된 입력입니다.");
                        }
                    } else {
                        System.out.println("====관리자 페이지 입니다.====");
                        System.out.println("1. 강의 등록");
                        System.out.println("2. 강의 수정");
                        System.out.println("3. 강의 조회");
                        System.out.println("4. 강의 삭제");
                        System.out.println("5. 로그아웃");
                        System.out.println("6. 종료");

                        System.out.print("메뉴 선택: ");
                        int choice = sc.nextInt();
                        switch (choice) {
                            case 1 -> registerLecture();
                            case 2 -> modifyLecture();
                            case 3 -> showAllLectures();
                            case 4 -> deleteLecture();
                            case 5 -> logout();
                            case 6 -> {
                                System.out.println("종료");
                                return;
                            }
                            default -> System.out.println("잘못된 입력입니다.");
                        }
                    }
                }
            } catch (Exception e) {
                System.out.println("오류: " + e.getMessage());
            }
        }

        // -------------------- 메뉴 출력 --------------------


    }

    private void logout() {
        if (!userService.isLoggedIn()) {
            System.out.println("현재 로그인된 사용자가 없습니다.");
            return;
        }

        userService.logout(); // UserService의 세션 초기화
        System.out.println("로그아웃이 완료되었습니다.");
    }

    private void cancelEnrollment() {
        System.out.print("이메일을 입력하세요 : ");
        String email = sc.next();
        sc.nextLine();
        enrollmentService.deleteEnrollments(email);
    }

    private void showMyEnrollments() {
        System.out.print("이메일을 입력하세요 : ");
        String email = sc.next();
        sc.nextLine();
        System.out.println(enrollmentService.findUserEnrollment(email));
    }

    private void applyForLecture() {
        User user = userService.getLoggedInUser();

        System.out.println("[수강 신청]");
        System.out.print("수강할 강의 ID 입력: ");
        long lectureId = sc.nextLong();
        sc.nextLine(); // 버퍼 비우기

        Lecture lecture = lectureService.lectureRepository.findById(lectureId);
        if (lecture == null) {
            System.out.println("해당 강의를 찾을 수 없습니다.");
            return;
        }


        enrollmentService.ApplicationForClass(user, lecture);
        System.out.println("수강 신청 완료: " + "학생: " + user.getName() + ", 강의 : " + lecture.getName());


    }


    private void modifyLecture() {
        System.out.print("수정할 강의 ID 입력: ");
        long lectureId = sc.nextLong();
        sc.nextLine();

        Lecture existingLecture = lectureService.lectureRepository.findById(lectureId);
        if (existingLecture == null) {
            System.out.println("해당 강의를 찾을 수 없습니다.");
            return;
        }

        System.out.println("수정할 정보를 입력하세요 (변경하지 않으려면 Enter 입력)");

        System.out.print("새로운 강의실 (" + existingLecture.getClassroom() + "): ");
        String classroomInput = sc.nextLine();
        String classroom = classroomInput.isEmpty() ? existingLecture.getClassroom() : classroomInput;

        System.out.print("새로운 강의명 (" + existingLecture.getName() + "): ");
        String nameInput = sc.nextLine();
        String name = nameInput.isEmpty() ? existingLecture.getName() : nameInput;

        System.out.print("새로운 전공 (" + existingLecture.getMajor() + "): ");
        String majorInput = sc.nextLine();
        String major = majorInput.isEmpty() ? existingLecture.getMajor() : majorInput;

        System.out.print("새로운 정원 (" + existingLecture.getCapacity() + "): ");
        String capacityInput = sc.nextLine();
        int capacity = capacityInput.isEmpty() ? existingLecture.getCapacity() : Integer.parseInt(capacityInput);

        Lecture updatedLecture = new Lecture(classroom, name, major, capacity, existingLecture.getCreatedAt());
        updatedLecture.setId(existingLecture.getId()); // ID 유지

        lectureService.updateLecture(updatedLecture, updatedLecture.getId());
        System.out.println("강의 정보 수정 완료: " + updatedLecture.getName());

    }


    private void deleteLecture() {
        System.out.println("삭제할 강의 번호 입력");
        int id = sc.nextInt();
        sc.nextLine();

        lectureService.deleteLecture(id);

        System.out.println("삭제 완료");
    }

    private void registerLecture() {
        System.out.println("강의 등록");

        System.out.print("강의실 입력: ");
        String classroom = sc.nextLine();

        System.out.print("강의명 입력: ");
        String name = sc.nextLine();

        System.out.print("전공 입력: ");
        String major = sc.nextLine();

        System.out.print("정원 입력: ");
        int capacity = sc.nextInt();
        sc.nextLine();


        Lecture newLecture = new Lecture(classroom, name, major, capacity, LocalDateTime.now());

        lectureService.registerLecture(newLecture);
        System.out.println("강의 등록 완료: " + name);

    }

    private void showAllLectures() {
        lectureService.findAll();
    }

    private void showMyInfo() {
        System.out.print("이메일을 입력하세요 : ");
        String email = sc.next();
        sc.nextLine();

        User myInfo = userService.findMyInfo(email);
        System.out.println(myInfo);
    }

    private void doLogin() {
        System.out.print("이메일을 입력하세요 : ");
        String email = sc.next();
        sc.nextLine();

        System.out.print("비밀번호를 입력하세요 : ");
        String password = sc.next();
        sc.nextLine();

        userService.login(email, password);
    }

    private void registerUser() {
        System.out.print("이메일 입력: ");
        String email = sc.nextLine();

        System.out.print("이름 입력: ");
        String name = sc.nextLine();

        System.out.print("비밀번호 입력: ");
        String password = sc.nextLine();

        System.out.print("전화번호 입력: ");
        String phoneNumber = sc.nextLine();

        System.out.print("역할 입력 (STUDENT / ADMIN): ");
        String roleInput = sc.nextLine().toUpperCase();
        Role role = Role.valueOf(roleInput);

        System.out.print("학년 입력: ");
        int grade = sc.nextInt();
        sc.nextLine();

        System.out.print("전공 입력: ");
        String major = sc.nextLine();

        User user = new User(email, name, password, phoneNumber, role, grade, major, LocalDateTime.now());
        userService.save(user);
    }

    private void modifyUserInfo() {
        try {
            System.out.print("수정할 회원 이메일 입력: ");
            String email = sc.nextLine();

            User existingUser = userService.findMyInfo(email); // 기존 사용자 조회
            if (existingUser == null) {
                System.out.println("해당 회원을 찾을 수 없습니다.");
                return;
            }

            System.out.print("현재 비밀번호 확인: ");
            String currentPassword = sc.nextLine();

// 필드별 입력 (Enter 시 기존 값 유지)
            System.out.println("수정할 정보를 입력하세요 (변경하지 않으려면 Enter 입력)");

            System.out.print("새로운 이름 (" + existingUser.getName() + "): ");
            String nameInput = sc.nextLine();
            String name = nameInput.isEmpty() ? existingUser.getName() : nameInput;

            System.out.print("새로운 비밀번호 (변경하지 않으려면 Enter): ");
            String newPasswordInput = sc.nextLine();
            String newPassword = newPasswordInput.isEmpty() ? existingUser.getPassword() : newPasswordInput;

            System.out.print("새로운 전화번호 (" + existingUser.getPhoneNumber() + "): ");
            String phoneInput = sc.nextLine();
            String phoneNumber = phoneInput.isEmpty() ? existingUser.getPhoneNumber() : phoneInput;

            System.out.print("새로운 역할 (" + existingUser.getRole() + "): ");
            String roleInput = sc.nextLine().toUpperCase();
            Role role = roleInput.isEmpty() ? existingUser.getRole() : Role.valueOf(roleInput);

            System.out.print("새로운 학년 (" + existingUser.getGrade() + "): ");
            String gradeInput = sc.nextLine();
            int grade = gradeInput.isEmpty() ? existingUser.getGrade() : Integer.parseInt(gradeInput);

            System.out.print("새로운 전공 (" + existingUser.getMajor() + "): ");
            String majorInput = sc.nextLine();
            String major = majorInput.isEmpty() ? existingUser.getMajor() : majorInput;

            User updatedUser = new User(email, name, newPassword, phoneNumber, role, grade, major, LocalDateTime.now()
            );

            userService.updateUser(updatedUser, currentPassword);

            System.out.println("회원 정보 수정 완료: " + name);

        } catch (IllegalArgumentException e) {
            System.out.println("회원 정보 수정 실패: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        new Application1().run();
    }
}
