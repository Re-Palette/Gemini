package com.repalette.controller;

import com.repalette.dto.ContactRequest;
import com.repalette.service.ContactService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class ContactController {

    @Autowired
    private ContactService contactService;

    // お問い合わせフォームからのPOSTリクエストを受け取る
    @PostMapping("/contact")
    public ResponseEntity<String> submitContact(@RequestBody ContactRequest request) {
        // Service層へ処理を委譲
        contactService.registerContact(request);
        return ResponseEntity.ok("お問い合わせを受け付けました。共に社会復帰のインフラを創りましょう！");
    }
}