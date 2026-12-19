package com.example.bsx.proxy;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

import com.example.bsx.model.Payment;

@FeignClient (
    // name of the OpenFeignClient
    name = "payments", 
    // the url is inside application.properties file
    url = "${name.service.url}"
)
public interface PaymentsProxy {
    @PostMapping ("/payment")
    Payment createPayment(
        @RequestHeader String requestId,
        @RequestBody Payment payment
    );
}
