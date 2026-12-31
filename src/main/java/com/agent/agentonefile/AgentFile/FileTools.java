package com.agent.agentonefile.AgentFile;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

@Service
public class FileTools {
    private static final Path BASE_DIR = Path.of("agent-file").toAbsolutePath().normalize();
    @Tool(description = "Create a new text file on disk with the given file name and content. Use this whenever the user asks to create, write, or save a file.")
    public String createFile(
            @ToolParam(description = "Relative file name or path inside agent-files, e.g. hello.txt or notes/todo.txt") String fileNme,
            @ToolParam(description = "The full text content to write inside the file") String content){
    try{
        Files.createDirectories(BASE_DIR);
        Path target = BASE_DIR.resolve(fileNme).normalize();
        if(!target.startsWith(BASE_DIR)){
            return "Error: file path must stay inside the agent-files folder.";
        }
        Path parent = target.getParent();
        if(parent != null){
            Files.createDirectories(parent);
        }
        Files.writeString(target,content, StandardCharsets.UTF_8);
        return "File created successfully at:" + target;
    }catch (IOException e){
        return "Error creating file: " + e.getMessage();
        }
    }
}
