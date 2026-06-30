package com.demo.transaction;
import jakarta.persistence.*;
@Entity
@Table(uniqueConstraints=@UniqueConstraint(columnNames="transactionId"))
public class Transaction{
@Id @GeneratedValue Long id;
String transactionId;
Double amount;
String status;
public String getTransactionId(){return transactionId;}
public void setTransactionId(String v){transactionId=v;}
public Double getAmount(){return amount;}
public void setAmount(Double v){amount=v;}
public String getStatus(){return status;}
public void setStatus(String v){status=v;}
}