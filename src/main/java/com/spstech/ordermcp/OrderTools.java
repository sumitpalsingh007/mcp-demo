package com.spstech.ordermcp;

import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * MCP tools exposed to AI clients (e.g. Claude Desktop).
 * Each @McpTool method becomes a capability the AI can discover and call.
 */
@Component
public class OrderTools {

    private final OrderRepository orders;

    public OrderTools(OrderRepository orders) {
        this.orders = orders;
    }

    @McpTool(name = "getOrderStatus",
             description = "Get the current status of an order by its ID")
    public String getOrderStatus(
            @McpToolParam(description = "The order ID", required = true) String orderId) {
        return orders.findStatus(orderId);
    }

    @McpTool(name = "searchOrders",
             description = "Search orders by customer name")
    public List<Order> searchOrders(
            @McpToolParam(description = "Customer full name", required = true) String customer) {
        return orders.findByCustomer(customer);
    }

    @McpTool(name = "cancelOrder",
             description = "Cancel an order by its ID")
    public String cancelOrder(
            @McpToolParam(description = "The order ID", required = true) String orderId) {
        return orders.cancel(orderId);
    }
}
