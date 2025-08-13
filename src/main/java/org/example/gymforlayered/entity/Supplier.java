package org.example.gymforlayered.entity;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@Getter
@Setter

public class Supplier {
    private String supplierId;
    private String name;
    private String contact;
    private String item;

}