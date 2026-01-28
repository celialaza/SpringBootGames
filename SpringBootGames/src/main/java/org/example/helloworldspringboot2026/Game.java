package org.example.helloworldspringboot2026;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Entity
@Data
@Table(name = "games", schema = "francisco")
public class Game {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Integer id;

    private String title;

    private String platform;

    private Integer year;

    private String description;

    private String imageUrl;

}