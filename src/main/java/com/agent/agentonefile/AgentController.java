package com.agent.agentonefile;

import com.agent.agentonefile.AgentFile.FileTools;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.ai.chat.client.ChatClient;

@RestController
public class AgentController {
    private final ChatClient chatClient;
    private final FileTools fileTools;
    public AgentController(ChatClient.Builder builder,FileTools fileTools){
        this.chatClient = builder.defaultSystem("You are a helpful file assistant. When asked to create a file, always call the createFile tool.").build();
        this.fileTools = fileTools;
    }

    @GetMapping("/agent")
    public String ask(@RequestParam String prompt){
        return chatClient.prompt().user(prompt).tools(fileTools).call().content();
    }


}
