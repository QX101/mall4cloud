package com.mall4j.cloud.customer.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * 话术配置实体
 *
 * @author mall4cloud
 * @since 2025-01-01
 */
@Entity
@Table(name = "cs_script_config")
public class ScriptConfig {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    /**
     * 话术类型
     */
    @Column(name = "script_type", nullable = false)
    private String scriptType;
    
    /**
     * 意图类型
     */
    @Column(name = "intent_type", nullable = false)
    private String intentType;
    
    /**
     * 话术内容
     */
    @Column(name = "content", nullable = false, columnDefinition = "TEXT")
    private String content;
    
    /**
     * 优先级
     */
    @Column(name = "priority", nullable = false)
    private Integer priority;
    
    /**
     * 是否启用
     */
    @Column(name = "is_enabled", nullable = false)
    private Boolean isEnabled;
    
    /**
     * 创建时间
     */
    @Column(name = "create_time", nullable = false)
    private LocalDateTime createTime;
    
    /**
     * 更新时间
     */
    @Column(name = "update_time", nullable = false)
    private LocalDateTime updateTime;
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getScriptType() {
        return scriptType;
    }
    
    public void setScriptType(String scriptType) {
        this.scriptType = scriptType;
    }
    
    public String getIntentType() {
        return intentType;
    }
    
    public void setIntentType(String intentType) {
        this.intentType = intentType;
    }
    
    public String getContent() {
        return content;
    }
    
    public void setContent(String content) {
        this.content = content;
    }
    
    public Integer getPriority() {
        return priority;
    }
    
    public void setPriority(Integer priority) {
        this.priority = priority;
    }
    
    public Boolean getIsEnabled() {
        return isEnabled;
    }
    
    public void setIsEnabled(Boolean isEnabled) {
        this.isEnabled = isEnabled;
    }
    
    public LocalDateTime getCreateTime() {
        return createTime;
    }
    
    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }
    
    public LocalDateTime getUpdateTime() {
        return updateTime;
    }
    
    public void setUpdateTime(LocalDateTime updateTime) {
        this.updateTime = updateTime;
    }
    
    @PrePersist
    protected void onCreate() {
        createTime = LocalDateTime.now();
        updateTime = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        updateTime = LocalDateTime.now();
    }
}
