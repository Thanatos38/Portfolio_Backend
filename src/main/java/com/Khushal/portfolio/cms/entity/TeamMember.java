package com.Khushal.portfolio.cms.entity;


import jakarta.persistence.Embeddable;
import lombok.*;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TeamMember {
    private String name;
    private String role;
}
