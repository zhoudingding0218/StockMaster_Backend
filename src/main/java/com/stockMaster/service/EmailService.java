package com.stockMaster.service;

public interface EmailService {

    void sendEMail(String to, String subject, String text);

}
