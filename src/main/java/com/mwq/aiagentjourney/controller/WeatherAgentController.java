package com.mwq.aiagentjourney.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WeatherAgentController {

    private final ChatClient chatClient;

    public WeatherAgentController(ChatClient.Builder builder) {
        this.chatClient = builder
                .defaultSystem("你是一个天气助手，使用工具查询真实天气")
                .build();
    }

    @GetMapping("/ask")
    public String ask(@RequestParam String question) {
        return chatClient.prompt()
                .user(question)
                .tools(new WeatherTools())  // 注册工具
                .call()
                .content();
    }
}
// 工具定义
class WeatherTools {
    @Tool(description = "查询指定城市的天气")
    public String getWeather(
            @ToolParam(description = "城市名称") String city) {
        // 实际项目接和风天气 API
        return city + "：晴，25°C，微风";
    }
}
