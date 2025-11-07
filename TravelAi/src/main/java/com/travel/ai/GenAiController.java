package com.travel.ai;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
@CrossOrigin(origins="*")
@RestController
public class GenAiController {
    ChatService chatService;
    ImageService imageService;
    public GenAiController(ChatService chatService,ImageService imageService){
        this.chatService=chatService;
        this.imageService=imageService;
    }

    @GetMapping("ask-ai")
    public String getResponse (String prompt){
        return chatService.getResponse(prompt);
    }
    @GetMapping("ask-ops")
    public String getResponseWithOption(String prompt){
        return chatService.getResponseWithOption(prompt);
    }

    @GetMapping("generate-img")
    public String generateImage(@RequestParam String prompt){
        return  imageService.generateImage(prompt).getResult().getOutput().getUrl();
    }
}
