package com.madhav.ecom_project.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "product")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private int id;
    @Column(name = "name", nullable = false)
    private String name;
    @Column(name = "description", nullable = true)
    private String desc;
    @Column(name = "brand", nullable = false)
    private String brand;
    @Positive(message = "Give the positive value")
    @Column(name = "price", nullable = false)
    private int price;
    @DateTimeFormat(pattern = "dd/MM/yyyy")
    @Column(name = "releaseDate", columnDefinition = "DATE", nullable = true)
    private Date releaseDate;
    @Column(name = "category", nullable = false)
    private String category;
    @Column(name = "availability", nullable = false)
    private boolean availability;
    @Max(value = 55, message = "maximum value 55")
    @Min(value = 5, message = "minimum value 5")
    @Column(name = "quantity", nullable = false)
    private int quantity;
    @Column(name = "image", nullable = false)
    private String imageName;
    @Column(name = "image_type", nullable = false)
    private String imageType;
    @Lob
    @Column(name = "image_data", columnDefinition = "LONGBLOB")
    private byte[] imageData;
}
