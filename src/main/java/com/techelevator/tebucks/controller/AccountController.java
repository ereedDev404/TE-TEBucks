package com.techelevator.tebucks.controller;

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
    //private AccountDao accountDao;

    public AccountController() {
        //TODO: make account dao
        //this.accountDao = new MemoryAccountDao;
    }

    @RequestMapping(path = "/balance", method = RequestMethod.GET)
    public Account getAccount() {
        return null;
    }

    public List<Transfer> getTransfers() {
        return null;
    }
}
