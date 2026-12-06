package com.bankapp.accounts.model;

import jakarta.persistence.*;

@Entity
@Table(name = "bankacct")
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "acct_id", unique = true, nullable = false)
    private Integer acctId;

    @Column(name = "name")
    private String name;

    @Column(name = "balance")
    private Double balance;

    @Column(name = "pin")
    private Integer pin;

    public Account() {
    }

    public Account(Integer acctId, String name, Double balance, Integer pin) {
        this.acctId = acctId;
        this.name = name;
        this.balance = balance;
        this.pin = pin;
    }

    public Integer getAcctId() {
        return acctId;
    }

    public void setAcctId(Integer acctId) {
        this.acctId = acctId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }

    public Integer getPin() {
        return pin;
    }

    public void setPin(Integer pin) {
        this.pin = pin;
    }

    @Override
    public String toString() {
        return "Account{" +
                "acctId=" + acctId +
                ", name='" + name + '\'' +
                ", balance=" + balance +
                ", pin=" + pin +
                '}';
    }
}
