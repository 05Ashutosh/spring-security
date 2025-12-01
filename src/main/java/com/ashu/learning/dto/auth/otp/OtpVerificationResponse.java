package com.ashu.learning.dto.auth.otp;

import lombok.Data;

@Data
public class OtpVerificationResponse {

    private String message;
    private boolean verified;
}
