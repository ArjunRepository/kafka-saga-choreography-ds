package com.javatechie.saga.payment.entity;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class UserBalance 
{
    @Id
    private int userId;
    private int price;
    
    public UserBalance() 
	{
	
	}
	public UserBalance(int userId, int price) 
	{
		this.userId = userId;
		this.price = price;
	}
	public int getUserId()
	{
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	@Override
	public String toString() {
		return "UserBalance [userId=" + userId + ", price=" + price + "]";
	}
}