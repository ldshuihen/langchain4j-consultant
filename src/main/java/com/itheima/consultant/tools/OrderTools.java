package com.itheima.consultant.tools;

/**
 * 文件名：OrderTools
 * 作者：24141
 * 创建日期：2026/3/30
 * 描述：
 */


import dev.langchain4j.agent.tool.Tool;
import org.springframework.stereotype.Component;

@Component("OrderTools")   // 必须与 @AiService 中的 tools = "OrderTools" 一致
public class OrderTools {

    @Tool("Validate order")
    public String validateOrder(String orderId) {
        System.out.println("调用了 validateOrder: " + orderId);
        return "Order " + orderId + " validated";
    }

    @Tool("Reserve inventory")
    public String reserveInventory(String orderId) {
        System.out.println("调用了 reserveInventory: " + orderId);
        return "Inventory reserved for order " + orderId;
    }

    @Tool("Charge payment")
    public String chargePayment(String orderId) {
        System.out.println("调用了 chargePayment: " + orderId);
        return "Payment charged for order " + orderId;
    }

    @Tool("Send confirmation email")
    public String sendConfirmationEmail(String orderId) {
        System.out.println("调用了 sendConfirmationEmail: " + orderId);
        return "Confirmation email sent for order " + orderId;
    }

    @Tool("Rollback order")
    public String rollbackOrder(String orderId) {
        System.out.println("调用了 rollbackOrder: " + orderId);
        return "Order " + orderId + " rolled back due to error";
    }
}