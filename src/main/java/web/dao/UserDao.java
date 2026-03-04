package web.dao;

import web.model.User;

import java.util.List;

public interface UserDao {
    void saveUser(User user);
    List<User> listUsers();
    void update(User user);
    void delete(Long id);
    User getUserById(Long id);
}
