package com.techelevator.tebucks.dao;

import com.techelevator.tebucks.model.Account;
import com.techelevator.tebucks.model.NewTransferDto;
import com.techelevator.tebucks.model.Transfer;
import com.techelevator.tebucks.model.TransferStatusUpdateDto;

import java.util.List;

public interface TransferDao {

    Transfer getTransferById(int id);

    Transfer createTransfer(NewTransferDto newTransferDto);

    Transfer updateStatus(TransferStatusUpdateDto statusUpdate, int id);

    List<Transfer> getTransfersByAccount(Account account);

}
