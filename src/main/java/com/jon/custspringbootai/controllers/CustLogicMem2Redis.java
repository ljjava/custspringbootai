package com.jon.custspringbootai.controllers;

import java.util.List;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.chat.messages.Message;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.alibaba.cloud.ai.dashscope.chat.DashScopeChatOptions;
import com.alibaba.cloud.ai.memory.redis.RedisChatMemoryRepository;

import jakarta.servlet.http.HttpServletResponse;
import static org.springframework.ai.chat.memory.ChatMemory.CONVERSATION_ID;

@RestController
public class CustLogicMem2Redis {
    private final ChatClient dashScopeChatClient;
    private final MessageWindowChatMemory messageWindowChatMemory;

    public CustLogicMem2Redis(ChatClient.Builder chatClientBuilder,
            RedisChatMemoryRepository redisChatMemoryRepository) {
        this.messageWindowChatMemory = MessageWindowChatMemory.builder().chatMemoryRepository(redisChatMemoryRepository)
                .maxMessages(100).build();
        this.dashScopeChatClient = chatClientBuilder.defaultSystem("你是一个博学的智能聊天助手，请根据用户提问回答！")
                .defaultAdvisors(MessageChatMemoryAdvisor.builder(messageWindowChatMemory).build())
                .defaultOptions(DashScopeChatOptions.builder().withTopP(0.7).build()).build();
    }

    @GetMapping("/mem/chat")
    public String simpleCHat(@RequestParam(value = "query", defaultValue = "你好，很高兴认识你，能简单介绍一下自己吗？") String param,
            HttpServletResponse response) {
        response.setCharacterEncoding("UTF-8");
        return dashScopeChatClient.prompt(param).advisors(a->a.param(CONVERSATION_ID, "ljjava")).call().content();
    }
    @GetMapping("/mem/messages")
    public  List<Message> simpleCHat(HttpServletResponse response) {
        response.setCharacterEncoding("UTF-8");
         return messageWindowChatMemory.get("ljjava");
    }
}
