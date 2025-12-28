// `src/main/java/com/guidev/orderproj/entities/Order.java`
    package com.guidev.orderproj.entities;

    import lombok.AllArgsConstructor;
    import lombok.Data;
    import lombok.NoArgsConstructor;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public class Order {

        private Integer code;
        private Double basic;
        private Double discount;
    }