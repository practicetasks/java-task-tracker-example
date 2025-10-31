import java.util.ArrayList;
import java.util.HashMap;

public class UserManager {
    // private ArrayList<User> users = new ArrayList<>();
    private HashMap<Integer, User> users = new HashMap<>();
    private int uniqueId = 1;

    // Получить всех пользователей.
    public ArrayList<User> getAll() {
        return new ArrayList<>(users.values());
    }

    // Получить пользователя по id.
    public User getById(int id) {
        return users.get(id);
//        for (User user : users) {
//            if (user.getId() == id) {
//                return user;
//            }
//        }
//        return null;
    }

    // Создание пользователя.
    public void create(User user) {
        for (User u : users.values()) {
            if (u.getLogin().equals(user.getLogin())) {
                System.out.println("Логин занят");
                return;
            }
        }

        user.setId(uniqueId);
        uniqueId++;
        users.put(user.getId(), user);
    }

    // Обновление пользователя.
    public void update(User user) {
        User existingUser = getById(user.getId());
        if (existingUser == null) {
            System.out.println("Пользователь с таким id не найден");
        } else {
            existingUser.setLogin(user.getLogin());
            existingUser.setName(user.getName());
        }
    }

    // Удаление пользователя по id.
    public void deleteById(int id) {
        users.remove(id);
//        for (int i = 0; i < users.size(); i++) {
//            if (users.get(i).getId() == id) {
//                users.remove(i);
//                break;
//            }
//        }
    }

    // Удаление всех пользователей.
    public void deleteAll() {
        users.clear();
    }
}
