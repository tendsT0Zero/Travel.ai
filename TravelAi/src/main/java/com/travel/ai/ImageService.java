package com.travel.ai;

import org.springframework.ai.image.ImagePrompt;
import org.springframework.ai.image.ImageResponse;
import org.springframework.ai.openai.OpenAiImageModel;
import org.springframework.stereotype.Service;

@Service
public class ImageService {
    private final OpenAiImageModel openAiImageModel;

    public ImageService(OpenAiImageModel openAiImageModel){
        this.openAiImageModel=openAiImageModel;
    }

    public ImageResponse generateImage(String prompt){
        ImageResponse response=openAiImageModel.call(
                new ImagePrompt(prompt)
        );
        return response;
    }
}
