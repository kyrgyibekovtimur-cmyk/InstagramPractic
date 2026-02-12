package service;

import models.User;

import java.util.List;

public interface UserService {

    String addNewUser(User user);
    User userUpdateById(Long id,String nickName,String password,String photo);
    User searchByName(String nickName);
    List<User> sortByAge(String order);
    List<User> filter(String condition,int age);
}
