package org.example.gymforlayered.entity;

import lombok.*;


@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString


public class DietPlan {
    private String dietPlanId;
    private String planName;
    private String food;
    private String drink;

}