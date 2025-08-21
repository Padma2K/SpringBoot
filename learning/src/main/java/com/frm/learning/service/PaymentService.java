package com.frm.learning.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.frm.learning.dto.PaymentRequest;
import com.frm.learning.dto.PaymentResponse;
import com.frm.learning.entity.PaymentEntity;
import com.frm.learning.repo.PaymentRepository;

@Service
public class PaymentService {

	@Autowired
	PaymentRepository pymtrepo;
	
	public PaymentResponse getPaymentDetailsbyId(PaymentRequest req) {
		
		PaymentResponse response = maptoObj(pymtrepo.getPaymentById(req));
		return response;
		
	}

	private PaymentResponse maptoObj(PaymentEntity pymtentity) {
		
		PaymentResponse res = new PaymentResponse();
		res.setPaymentId(pymtentity.getPaymentID());
		res.setCurrency(pymtentity.getPaymentCurrency());
		res.setAmt(pymtentity.getPaymentAmount());
		
		return res;
	}
}
