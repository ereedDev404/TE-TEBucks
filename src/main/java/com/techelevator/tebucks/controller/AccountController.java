package com.techelevator.tebucks.controller;

import com.techelevator.tebucks.dao.AccountDao;
import com.techelevator.tebucks.dao.JdbcAccountDao;
import com.techelevator.tebucks.model.Account;
import com.techelevator.tebucks.model.Transfer;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/account")
public class AccountController {

    //TODO: make account dao
    private AccountDao accountDao;
    //private AccountDao accountDao;

    public AccountController() {
        //TODO: make account dao
        this.accountDao = new JdbcAccountDao();
        //this.accountDao = new MemoryAccountDao;
    }

    //idk what this is supposed to be, API doc isnt clear
    @RequestMapping(path = "/balance", method = RequestMethod.GET)
    public Account getAccount() {
        //TODO: make account dao
        //return accountDao.getAccount();
        return null;
    }

    @RequestMapping(path = "/transfers", method = RequestMethod.GET)
    public List<Transfer> getTransfers() {
        //TODO: make account dao
        //return accountDao.getTransfers();
        return null;
    }
}
