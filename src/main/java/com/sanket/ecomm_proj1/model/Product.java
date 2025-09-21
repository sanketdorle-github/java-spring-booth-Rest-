package com.sanket.ecomm_proj1.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;
import java.util.Date;


@Entity
//lombok settings in  model
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String description;
    private String brand;
    private BigDecimal price;
    private String category;

//    @JsonFormat(shape = JsonFormat.Shape.STRING,pattern = "dd-MM-yyyy")
    private Date release_date;
    private boolean available;
    private int quantity;

    private String imageName;
    private String imageType;
    @Lob
    private byte[] imageDate;

//    public byte[] getImageDate() {
//        return imageDate;
//    }

    public void setImageName(String originalFilename) {
        this.imageName=originalFilename;
    }

    public void setImageType(String contentType) {
        this.imageType=contentType;
    }

    public void setImageDate(byte[] bytes) {
        this.imageDate=bytes;
    }
}
