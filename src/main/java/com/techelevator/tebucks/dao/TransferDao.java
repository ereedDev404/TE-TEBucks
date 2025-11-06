package com.techelevator.tebucks.dao;

import com.techelevator.tebucks.model.NewTransferDto;
import com.techelevator.tebucks.model.Transfer;

public interface TransferDao {

    Transfer getTransferById(int id);

    Transfer createTransfer(NewTransferDto newTransferDto);

    Transfer update(int id);

}
