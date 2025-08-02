package com.gestionheritage.entities;

import jakarta.persistence.Entity;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ArticleEnSolde extends Article{
    private float remise;

}
