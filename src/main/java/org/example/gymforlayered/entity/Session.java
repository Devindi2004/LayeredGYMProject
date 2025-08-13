package org.example.gymforlayered.entity;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
@ToString


public class Session {
    private String sessionId;
    private String classID;
    private String type;
    private String time;
    private String date;


}