package com.example.mail.Conroller;



import com.example.mail.Model.ContactRequest;
import com.example.mail.services.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/contact")
@CrossOrigin(origins = "*") // allow Angular to call
public class ContactController {

    @Autowired
    private EmailService emailService;

    @PostMapping
    public String sendContact(@RequestBody ContactRequest request) {
        try {
            emailService.sendContactEmail(request);
            return "Message sent successfully!";
        } catch (Exception e) {
            e.printStackTrace();
            return "Failed to send message: " + e.getMessage();
        }
    }
}
