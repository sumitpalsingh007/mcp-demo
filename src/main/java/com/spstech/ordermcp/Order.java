package com.spstech.ordermcp;

/** Simple order record returned to the AI client. */
public record Order(String id, String customer, String item, String status) {
}
