package org.example.camadas.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Repository;

@Data
@AllArgsConstructor

public class User {
    private long id;
    private String nome;
    private String email;
}
