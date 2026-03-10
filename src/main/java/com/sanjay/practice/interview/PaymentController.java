package com.sanjay.practice.interview;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController("/payments")
public class PaymentController {
    Map<String, String> keyMap=new HashMap<>();
    @PostMapping("/add-payment")
    public String addPayment(@RequestBody Payment payment, @RequestHeader("pay-key") String payKey){

         if(!keyMap.containsKey(payment.getFromAccount()) && !keyMap.containsValue(payKey)){


         }else{

         }

        return  "";
    }
}
