package chatbot;

import org.springframework.web.bind.annotation.*;

@RestController
public class WebhookController {

    @PostMapping("/webhook")
    public String getReply(@RequestBody MessageRequest request) {

        String msg = request.getMessage();

        // Log message
        System.out.println("User sent: " + msg);

        if (msg.equalsIgnoreCase("Hi")) {
            return "Hello";
        } 
        else if (msg.equalsIgnoreCase("Bye")) {
            return "Goodbye";
        } 
        else {
            return "I don't understand";
        }
    }
}