package com.mall4j.cloud.customer.controller;

import com.mall4j.cloud.customer.entity.SessionRecord;
import com.mall4j.cloud.customer.intent.IntentRecognizer;
import com.mall4j.cloud.customer.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 智能客服控制器
 *
 * @author mall4cloud
 * @since 2025-01-01
 */
@RestController
@RequestMapping("/api/cs")
public class CustomerServiceController {
    
    @Autowired
    private CustomerService customerService;
    
    /**
     * 处理用户消息
     * @param userId 用户ID
     * @param sessionId 会话ID
     * @param userInput 用户输入
     * @return 响应结果
     */
    @PostMapping("/message")
    public ResponseEntity<Map<String, Object>> handleMessage(
            @RequestParam Long userId,
            @RequestParam String sessionId,
            @RequestBody String userInput) {
        
        String response = customerService.handleUserMessage(userId, sessionId, userInput);
        
        return ResponseEntity.ok(Map.of(
            "success", true,
            "response", response,
            "sessionId", sessionId
        ));
    }
    
    /**
     * 识别用户意图
     * @param userInput 用户输入
     * @return 意图识别结果
     */
    @PostMapping("/intent/recognize")
    public ResponseEntity<IntentRecognizer.IntentResult> recognizeIntent(@RequestBody String userInput) {
        IntentRecognizer.IntentResult result = customerService.recognizeIntent(userInput);
        return ResponseEntity.ok(result);
    }
    
    /**
     * 获取会话记录
     * @param sessionId 会话ID
     * @return 会话记录列表
     */
    @GetMapping("/session/{sessionId}/records")
    public ResponseEntity<List<SessionRecord>> getSessionRecords(@PathVariable String sessionId) {
        List<SessionRecord> records = customerService.getSessionRecords(sessionId);
        return ResponseEntity.ok(records);
    }
    
    /**
     * 切换到人工客服
     * @param sessionId 会话ID
     * @param userId 用户ID
     * @return 切换结果
     */
    @PostMapping("/session/{sessionId}/switch-human")
    public ResponseEntity<Map<String, Object>> switchToHumanService(
            @PathVariable String sessionId,
            @RequestParam Long userId) {
        
        Boolean success = customerService.switchToHumanService(sessionId, userId);
        
        return ResponseEntity.ok(Map.of(
            "success", success,
            "message", success ? "已切换到人工客服" : "切换失败"
        ));
    }
    
    /**
     * 获取客服状态
     * @param customerServiceId 客服ID
     * @return 客服状态
     */
    @GetMapping("/status/{customerServiceId}")
    public ResponseEntity<Map<String, Object>> getCustomerServiceStatus(@PathVariable Long customerServiceId) {
        Integer status = customerService.getCustomerServiceStatus(customerServiceId);
        return ResponseEntity.ok(Map.of("status", status));
    }
}
