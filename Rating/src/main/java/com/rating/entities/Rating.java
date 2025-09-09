package com.rating.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.GenericGenerator;

@Entity
@Table(name = "rating")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Rating {

    @Id
    @GeneratedValue(generator = "uuid2")
    @GenericGenerator(name = "uuid2", strategy = "uuid2")
    @Column(name = "serialkey", updatable = false, nullable = false, length = 36)
    private String serialkey;

    private Long id;
    private Long hotelid;
    private String hotelfeedback;
    private String hotelname;
    private String rating;
}
