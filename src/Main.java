public class Main {
    public static void main(String[] args) {
        UserManager userManager = new UserManager();

        User user = new User("bob123", "Bob");

        userManager.create(user);
        System.out.println(user.getId()); // 1

        User user2 = new User("jack", "Jack");
        userManager.create(user2);
        System.out.println(user2.getId()); // 2


        User updatingUser = new User("robert228", "Robert");
        updatingUser.setId(1);
        userManager.update(updatingUser);

        for (User u : userManager.getAll()) {
            System.out.println(u.getLogin());
        }

        User user3 = new User("jack", "Jack");
        System.out.println(userManager.getAll().size()); // 2
        userManager.create(user3);
        System.out.println(userManager.getAll().size()); // 2


    }
}
