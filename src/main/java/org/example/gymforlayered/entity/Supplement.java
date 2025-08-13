package org.example.gymforlayered.entity;

import lombok.*;


@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString

public class Supplement {
    private String supplimentId;
    private String name;
    private String description;
    private String price;
    private String quantity;

}