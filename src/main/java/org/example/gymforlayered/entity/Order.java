package org.example.gymforlayered.entity;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
@Getter
@Setter

    public class Order {
        private String orderId;
        private String memberId;
        private String name;
        private String date;
        private String amount;

}