package com.techelevator.tebucks.model;

/*
    "transferStatus" : "A string for the transer status: Pending, Approved, or Rejected"
 */

public class TransferStatusUpdateDto {
    private String transferStatus;

    public String getTransferStatus() {
        return transferStatus;
    }

    public void setTransferStatus(String transferStatus) {
        this.transferStatus = transferStatus;
    }
}
