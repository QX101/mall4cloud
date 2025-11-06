package com.mall4j.cloud.customer.intent;

import cn.hutool.core.util.StrUtil;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 基于规则的意图识别器
 *
 * @author mall4cloud
 * @since 2025-01-01
 */
@Component
public class RuleBasedIntentRecognizer implements IntentRecognizer {
    
    // 意图类型常量
    public static final String INTENT_PRODUCT_QUERY = "product_query";
    public static final String INTENT_ORDER_QUERY = "order_query";
    public static final String INTENT_LOGISTICS_QUERY = "logistics_query";
    public static final String INTENT_RETURN_REFUND = "return_refund";
    public static final String INTENT_PRICE_INQUIRY = "price_inquiry";
    public static final String INTENT_STOCK_INQUIRY = "stock_inquiry";
    public static final String INTENT_HUMAN_SERVICE = "human_service";
    public static final String INTENT_UNKNOWN = "unknown";
    
    // 正则表达式模式
    private static final Pattern PRODUCT_PATTERN = Pattern.compile(".*(商品|产品|货物|东西).*", Pattern.CASE_INSENSITIVE);
    private static final Pattern ORDER_PATTERN = Pattern.compile(".*(订单|单号|购买记录|交易).*", Pattern.CASE_INSENSITIVE);
    private static final Pattern LOGISTICS_PATTERN = Pattern.compile(".*(物流|快递|配送|运输|跟踪).*", Pattern.CASE_INSENSITIVE);
    private static final Pattern RETURN_REFUND_PATTERN = Pattern.compile(".*(退货|退款|退换|售后).*", Pattern.CASE_INSENSITIVE);
    private static final Pattern PRICE_PATTERN = Pattern.compile(".*(价格|多少钱|价位|售价).*", Pattern.CASE_INSENSITIVE);
    private static final Pattern STOCK_PATTERN = Pattern.compile(".*(库存|有没有货|现货|缺货).*", Pattern.CASE_INSENSITIVE);
    private static final Pattern HUMAN_SERVICE_PATTERN = Pattern.compile(".*(人工|客服|转接|真人).*", Pattern.CASE_INSENSITIVE);
    private static final Pattern ORDER_NUMBER_PATTERN = Pattern.compile("(订单号|单号)[:：]?\s*(\w+)", Pattern.CASE_INSENSITIVE);
    private static final Pattern PRODUCT_NAME_PATTERN = Pattern.compile(".*(商品|产品)[:：]?\s*([^。，！？]+)", Pattern.CASE_INSENSITIVE);
    
    @Override
    public IntentResult recognizeIntent(String userInput) {
        if (StrUtil.isBlank(userInput)) {
            return new IntentResult(INTENT_UNKNOWN, new HashMap<>());
        }
        
        // 提取参数
        Map<String, Object> parameters = extractParameters(userInput);
        
        // 识别意图类型
        String intentType = determineIntentType(userInput, parameters);
        
        return new IntentResult(intentType, parameters);
    }
    
    /**
     * 提取用户输入中的参数
     */
    private Map<String, Object> extractParameters(String userInput) {
        Map<String, Object> parameters = new HashMap<>();
        
        // 提取订单号
        Matcher orderNumberMatcher = ORDER_NUMBER_PATTERN.matcher(userInput);
        if (orderNumberMatcher.find()) {
            parameters.put("orderNumber", orderNumberMatcher.group(2));
        }
        
        // 提取商品名称
        Matcher productNameMatcher = PRODUCT_NAME_PATTERN.matcher(userInput);
        if (productNameMatcher.find()) {
            parameters.put("productName", productNameMatcher.group(2));
        }
        
        // 提取其他参数...
        
        return parameters;
    }
    
    /**
     * 确定意图类型
     */
    private String determineIntentType(String userInput, Map<String, Object> parameters) {
        // 优先匹配人工服务意图
        if (HUMAN_SERVICE_PATTERN.matcher(userInput).find()) {
            return INTENT_HUMAN_SERVICE;
        }
        
        // 匹配订单查询意图
        if (ORDER_PATTERN.matcher(userInput).find() || parameters.containsKey("orderNumber")) {
            return INTENT_ORDER_QUERY;
        }
        
        // 匹配物流查询意图
        if (LOGISTICS_PATTERN.matcher(userInput).find()) {
            return INTENT_LOGISTICS_QUERY;
        }
        
        // 匹配退货退款意图
        if (RETURN_REFUND_PATTERN.matcher(userInput).find()) {
            return INTENT_RETURN_REFUND;
        }
        
        // 匹配商品查询意图
        if (PRODUCT_PATTERN.matcher(userInput).find() || parameters.containsKey("productName")) {
            // 检查是否同时包含价格查询
            if (PRICE_PATTERN.matcher(userInput).find()) {
                return INTENT_PRICE_INQUIRY;
            }
            // 检查是否同时包含库存查询
            if (STOCK_PATTERN.matcher(userInput).find()) {
                return INTENT_STOCK_INQUIRY;
            }
            return INTENT_PRODUCT_QUERY;
        }
        
        // 匹配价格查询意图
        if (PRICE_PATTERN.matcher(userInput).find()) {
            return INTENT_PRICE_INQUIRY;
        }
        
        // 匹配库存查询意图
        if (STOCK_PATTERN.matcher(userInput).find()) {
            return INTENT_STOCK_INQUIRY;
        }
        
        // 无法识别的意图
        return INTENT_UNKNOWN;
    }
}
