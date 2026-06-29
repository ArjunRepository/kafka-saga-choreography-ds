package com.javatechie.saga.commons.event;

import com.javatechie.saga.commons.dto.PaymentRequestDto;

import java.util.Date;
import java.util.UUID;

public class PaymentEvent implements Event
{
    private UUID eventId=UUID.randomUUID();
    private Date eventDate=new Date();
    private PaymentRequestDto paymentRequestDto;
    private PaymentStatus paymentStatus;

    
    public PaymentEvent() 
    {
	}

	@Override
    public UUID getEventId() 
	{
        return eventId;
    }

    @Override
    public Date getDate() 
    {
        return eventDate;
    }

    public PaymentEvent(PaymentRequestDto paymentRequestDto, PaymentStatus paymentStatus)
    {
        this.paymentRequestDto = paymentRequestDto;
        this.paymentStatus = paymentStatus;
    }

	public Date getEventDate()
	{
		return eventDate;
	}

	public void setEventDate(Date eventDate)
	{
		this.eventDate = eventDate;
	}

	public PaymentRequestDto getPaymentRequestDto()
	{
		return paymentRequestDto;
	}

	public void setPaymentRequestDto(PaymentRequestDto paymentRequestDto) 
	{
		this.paymentRequestDto = paymentRequestDto;
	}

	public PaymentStatus getPaymentStatus() 
	{
		return paymentStatus;
	}

	public void setPaymentStatus(PaymentStatus paymentStatus)
	{
		this.paymentStatus = paymentStatus;
	}

	public void setEventId(UUID eventId) 
	{
		this.eventId = eventId;
	}

	@Override
	public String toString() 
	{
		return "PaymentEvent [eventId=" + eventId + ", eventDate=" + eventDate + ", paymentRequestDto="
				+ paymentRequestDto + ", paymentStatus=" + paymentStatus + "]";
	}
}