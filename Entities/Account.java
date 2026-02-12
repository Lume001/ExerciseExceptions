package POOudemy.ExercicioPoo6.Entities;

import POOudemy.ExercicioPoo6.Entities.Exceptions.DomainLimit;

public class Account {
    private Integer number;
    private String holder;
    private Double balance;
    private Double withdrawLimit;

    public Account(Integer number, String holder, Double balance, Double withdrawLimit) {
        this.number = number;
        this.holder = holder;
        this.balance = balance;
        this.withdrawLimit = withdrawLimit;
    }

    public Integer getNumber() {
        return number;
    }

    public void setNumber(Integer number) {
        this.number = number;
    }

    public String getHolder() {
        return holder;
    }

    public void setHolder(String holder) {
        this.holder = holder;
    }

    public Double getBalance() {
        return balance;
    }

    public Double getWithdrawLimit() {
        return withdrawLimit;
    }

    public void deposit(Double amount){

    }
    public void withdraw(Double amount)throws DomainLimit {

        if (withdrawLimit < amount){
            throw new DomainLimit("The amount exceeds withdraw limit");

        } else if (getBalance() < amount){
            throw new DomainLimit("Not enough balance");
        } else{
             balance = balance - amount;
            System.out.println("New Balance: "+ getBalance());
        }

    }
}
