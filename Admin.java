public class Admin extends User {

    public Admin(int id, String username, String password) {
        super(id, username, password);
    }

    public boolean deletePost(User user, Post post) {

        if (user == null || post == null)
            return false;

        for (int i = 0; i < user.postCount; i++) {

            if (user.posts[i] == post) {

                for (int j = i; j < user.postCount - 1; j++) {
                    user.posts[j] = user.posts[j + 1];
                }

                user.posts[--user.postCount] = null;
                return true;
            }
        }

        return false;
    }

    public boolean removeUser(User[] users, int userCount, User target) {

        if (users == null || target == null)
            return false;

        int index = -1;

        for (int i = 0; i < userCount; i++) {
            if (users[i] == target) {
                index = i;
                break;
            }
        }

        if (index == -1)
            return false;

        for (int i = 0; i < userCount; i++) {

            User u = users[i];

            if (u != null && u != target) {
                u.unfollowUser(target);
                target.unfollowUser(u);
            }
        }

        for (int i = index; i < userCount - 1; i++) {
            users[i] = users[i + 1];
        }

        users[userCount - 1] = null;

        return true;
    }
}