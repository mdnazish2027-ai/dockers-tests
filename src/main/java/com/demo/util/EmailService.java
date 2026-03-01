package com.demo.util;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

//@Service
//public class EmailService {
//
//    @Autowired
//    private JavaMailSender javamailSender;
//
//    public void sendEmail(String to, String subject, String message) {
//
//        // Create a SimpleMailMessage object
//        SimpleMailMessage smm = new SimpleMailMessage();
//
//        smm.setTo(to); 
//        smm.setTo(subject);
//        smm.setText(message);
//
//        // Send mail
//        javamailSender.send(smm);
//
//    }
//}
//
