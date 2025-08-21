package com.frm.learning.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.frm.learning.dto.PaymentRequest;
import com.frm.learning.dto.PaymentResponse;
import com.frm.learning.service.PaymentService;

@RestController
@RequestMapping("/payments")
public class PaymentController {

	@Autowired
	PaymentService pymtService;
	
	@GetMapping("/{id}")
	public ResponseEntity<PaymentResponse> getPaymentById(@PathVariable long id){
		
		PaymentRequest internalObjReq = new PaymentRequest();
		internalObjReq.setPaymentId(id);
		
		PaymentResponse response = pymtService.getPaymentDetailsbyId(internalObjReq);
		
		return ResponseEntity.ok(response);
	}
}
