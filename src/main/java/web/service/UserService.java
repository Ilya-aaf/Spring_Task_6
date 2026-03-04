package web.service;

import web.model.User;

import java.util.List;

public interface UserService {
    void saveUser(User user);
    List<User> listUsers();
    void update(User user);
    void delete(Long id);
    User getUserById(Long id);
}
