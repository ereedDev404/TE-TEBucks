package com.techelevator.tebucks.controller;

import com.techelevator.tebucks.dao.JdbcUserDao;
import com.techelevator.tebucks.dao.UserDao;
import com.techelevator.tebucks.model.User;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private UserDao userDao;
    //TODO: this doesnt seem right
    JdbcTemplate jdbcTemplate = new JdbcTemplate();

    public UserController() {
        this.userDao = new JdbcUserDao(jdbcTemplate);
    }

    @RequestMapping(method = RequestMethod.GET)
    public List<User> list() {
        return userDao.getUsers();
    }
}
