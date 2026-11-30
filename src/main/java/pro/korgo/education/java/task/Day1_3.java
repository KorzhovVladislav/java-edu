package pro.korgo.education.java.task;

import pro.korgo.education.java.model.User;

import java.util.List;
import java.util.Objects;

public class Day1_3 {

    static void main() {
        Day1_3 test = new Day1_3();

        System.out.println(test.refactoredIn25JavaStyle(List.of(new User(true,  18, "123asd"), new User(false, 21, "asdasd"))));
    }

    private List<String> refactoredIn25JavaStyle(List<User> users) {
        return users.stream()
                .filter(user -> user.active() && user.age() > 18)
                .map(User::name)
                .filter(Objects::nonNull)
                .map(String::toUpperCase)
                .sorted()
//                .collect(Collectors.toList());
                .toList();
    }
}
