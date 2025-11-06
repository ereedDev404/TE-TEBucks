package com.techelevator.tebucks.dao;

import com.techelevator.tebucks.model.Transfer;

public interface TransferDao {

    Transfer get(int id);

    Transfer create();

    Transfer update(int id);

}
