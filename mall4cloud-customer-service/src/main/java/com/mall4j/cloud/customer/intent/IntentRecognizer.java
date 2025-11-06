package com.mall4j.cloud.customer.intent;

import java.util.Map;

/**
 * 意图识别接口
 *
 * @author mall4cloud
 * @since 2025-01-01
 */
public interface IntentRecognizer {
    
    /**
     * 识别用户意图
     * @param userInput 用户输入的自然语言文本
     * @return 意图识别结果，包含意图类型和参数
     */
    IntentResult recognizeIntent(String userInput);
    
    /**
     * 意图识别结果
     */
    class IntentResult {
        private String intentType;
        private Map<String, Object> parameters;
        
        public IntentResult(String intentType, Map<String, Object> parameters) {
            this.intentType = intentType;
            this.parameters = parameters;
        }
        
        // Getters and Setters
        public String getIntentType() {
            return intentType;
        }
        
        public void setIntentType(String intentType) {
            this.intentType = intentType;
        }
        
        public Map<String, Object> getParameters() {
            return parameters;
        }
        
        public void setParameters(Map<String, Object> parameters) {
            this.parameters = parameters;
        }
    }
}
