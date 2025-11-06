package com.mall4j.cloud.customer.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * 会话记录实体
 *
 * @author mall4cloud
 * @since 2025-01-01
 */
@Entity
@Table(name = "cs_session_record")
public class SessionRecord {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    /**
     * 用户ID
     */
    @Column(name = "user_id", nullable = false)
    private Long userId;
    
    /**
     * 用户名
     */
    @Column(name = "user_name")
    private String userName;
    
    /**
     * 客服ID
     */
    @Column(name = "customer_service_id")
    private Long customerServiceId;
    
    /**
     * 客服名称
     */
    @Column(name = "customer_service_name")
    private String customerServiceName;
    
    /**
     * 会话ID
     */
    @Column(name = "session_id", nullable = false, unique = true)
    private String sessionId;
    
    /**
     * 消息内容
     */
    @Column(name = "content", nullable = false, columnDefinition = "TEXT")
    private String content;
    
    /**
     * 消息类型：1-用户消息，2-机器人消息，3-人工客服消息
     */
    @Column(name = "message_type", nullable = false)
    private Integer messageType;
    
    /**
     * 意图类型
     */
    @Column(name = "intent_type")
    private String intentType;
    
    /**
     * 是否已读
     */
    @Column(name = "is_read", nullable = false)
    private Boolean isRead;
    
    /**
     * 创建时间
     */
    @Column(name = "create_time", nullable = false)
    private LocalDateTime createTime;
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Long getUserId() {
        return userId;
    }
    
    public void setUserId(Long userId) {
        this.userId = userId;
    }
    
    public String getUserName() {
        return userName;
    }
    
    public void setUserName(String userName) {
        this.userName = userName;
    }
    
    public Long getCustomerServiceId() {
        return customerServiceId;
    }
    
    public void setCustomerServiceId(Long customerServiceId) {
        this.customerServiceId = customerServiceId;
    }
    
    public String getCustomerServiceName() {
        return customerServiceName;
    }
    
    public void setCustomerServiceName(String customerServiceName) {
        this.customerServiceName = customerServiceName;
    }
    
    public String getSessionId() {
        return sessionId;
    }
    
    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }
    
    public String getContent() {
        return content;
    }
    
    public void setContent(String content) {
        this.content = content;
    }
    
    public Integer getMessageType() {
        return messageType;
    }
    
    public void setMessageType(Integer messageType) {
        this.messageType = messageType;
    }
    
    public String getIntentType() {
        return intentType;
    }
    
    public void setIntentType(String intentType) {
        this.intentType = intentType;
    }
    
    public Boolean getIsRead() {
        return isRead;
    }
    
    public void setIsRead(Boolean isRead) {
        this.isRead = isRead;
    }
    
    public LocalDateTime getCreateTime() {
        return createTime;
    }
    
    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }
    
    @PrePersist
    protected void onCreate() {
        createTime = LocalDateTime.now();
        isRead = false;
    }
}
