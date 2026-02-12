package dao;

import models.User;
import java.util.List;

public interface UserDao {


    void save(User user);
    User findById(Long id);
    User findByNickName(String nickName);
    List<User> getAll();
}
