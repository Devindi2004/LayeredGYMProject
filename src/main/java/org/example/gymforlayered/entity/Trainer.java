package org.example.gymforlayered.entity;

import lombok.*;


@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString

public class Trainer {
    private String trainerId;
    private String name;
    private String contact;
    private String specialization;

}