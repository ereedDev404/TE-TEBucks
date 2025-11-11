package com.techelevator.tebucks.model;

/*
{
    description*	string
    username_from*	string
    username_to*	string
    amount*	number($double)
    log_id	integer($int32)
    createdDate	string($date-time)
}
 */

public class Log {
    private String description;
    private String username_from;
    private String username_to;
    private double amount;
    private int log_id;
    private String createdDate;

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getUsername_from() {
        return username_from;
    }

    public void setUsername_from(String username_from) {
        this.username_from = username_from;
    }

    public String getUsername_to() {
        return username_to;
    }

    public void setUsername_to(String username_to) {
        this.username_to = username_to;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public int getLog_id() {
        return log_id;
    }

    public void setLog_id(int log_id) {
        this.log_id = log_id;
    }

    public String getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(String createdDate) {
        this.createdDate = createdDate;
    }

    @Override
    public String toString() {
        return "Log{" +
                "description='" + description + '\'' +
                ", username_from='" + username_from + '\'' +
                ", username_to='" + username_to + '\'' +
                ", amount=" + amount +
                ", log_id=" + log_id +
                ", createdDate='" + createdDate + '\'' +
                '}';
    }
}
