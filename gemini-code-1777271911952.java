package com.repalette.service;

import com.repalette.dto.ContactRequest;
import com.repalette.entity.PartnerInquiry;
import com.repalette.repository.PartnerInquiryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ContactService {

    @Autowired
    private PartnerInquiryRepository repository;

    public void registerContact(ContactRequest request) {
        // Entityに変換
        PartnerInquiry inquiry = new PartnerInquiry();
        inquiry.setName(request.getName());
        inquiry.setEmail(request.getEmail());
        inquiry.setPartnerType(request.getPartnerType());
        inquiry.setMessage(request.getMessage());
        
        // データベースに保存（Repository層の呼び出し）
        repository.save(inquiry);
        
        // ※ここに自動返信メールを送信するロジックなどを追加できます
    }
}