package com.frm.learning.repo;

import org.springframework.stereotype.Repository;

import com.frm.learning.dto.PaymentRequest;
import com.frm.learning.entity.PaymentEntity;

@Repository
public class PaymentRepository {
	
	public PaymentEntity getPaymentById(PaymentRequest req) {
		
		PaymentEntity payment = executeQuery(req);
		return payment;
	}

	private PaymentEntity executeQuery(PaymentRequest req) {
		
		PaymentEntity pymt = new PaymentEntity();
		pymt.setPaymentID(req.getPaymentId());
		pymt.setPaymentCurrency("INR");
		pymt.setPaymentAmount(10.10);
		return pymt;
	}
}
