package com.mall4j.cloud.customer.service;

import com.mall4j.cloud.customer.entity.SessionRecord;
import com.mall4j.cloud.customer.intent.IntentRecognizer;

import java.util.List;
import java.util.Map;

/**
 * 智能客服服务接口
 *
 * @author mall4cloud
 * @since 2025-01-01
 */
public interface CustomerService {
    
    /**
     * 处理用户消息
     * @param userId 用户ID
     * @param sessionId 会话ID
     * @param userInput 用户输入的自然语言文本
     * @return 智能客服的响应
     */
    String handleUserMessage(Long userId, String sessionId, String userInput);
    
    /**
     * 识别用户意图
     * @param userInput 用户输入的自然语言文本
     * @return 意图识别结果
     */
    IntentRecognizer.IntentResult recognizeIntent(String userInput);
    
    /**
     * 获取会话记录
     * @param sessionId 会话ID
     * @return 会话记录列表
     */
    List<SessionRecord> getSessionRecords(String sessionId);
    
    /**
     * 切换到人工客服
     * @param sessionId 会话ID
     * @param userId 用户ID
     * @return 是否切换成功
     */
    Boolean switchToHumanService(String sessionId, Long userId);
    
    /**
     * 获取人工客服状态
     * @param customerServiceId 客服ID
     * @return 客服状态：1-在线，2-忙碌，3-离线
     */
    Integer getCustomerServiceStatus(Long customerServiceId);
    
    /**
     * 保存会话记录
     * @param sessionRecord 会话记录
     */
    void saveSessionRecord(SessionRecord sessionRecord);
}
