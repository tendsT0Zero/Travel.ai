package com.travel.ai;

import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.stereotype.Service;

@Service
public class ChatService {
    private final ChatModel chatModel;
    private String additionalPrompt=" if the prompt contains normal conversation starting greetings or"
            + "conversation closing greetings or travel related asking then only response your own."
            + "otherwise ask the user to give a travel related prompt.";
    public ChatService(ChatModel chatModel){
        this.chatModel=chatModel;
    }

    public String getResponse(String prompt){
        return chatModel.call(prompt+additionalPrompt);
    }
    public String getResponseWithOption(String prompt){
        ChatResponse response= chatModel.call(
                new Prompt(
                        prompt+additionalPrompt,
                        OpenAiChatOptions.builder().model("gpt-oss-20b:free")
                                .temperature(0.4)
                                .build()
                ));
        return response.getResult().getOutput().getText();
    }
}
