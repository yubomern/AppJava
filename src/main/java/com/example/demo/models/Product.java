package com.example.demo.models;




import com.example.demo.models.audit.DateAudit;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Getter
@NoArgsConstructor
@Entity
public class Product extends DateAudit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public void setId(Long id) {
        this.id = id;
    }

    public void setProdName(String prodName) {
        this.prodName = prodName;
    }

    public void setSerie(String serie) {
        this.serie = serie;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public void setCover(String cover) {
        this.cover = cover;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setLigneNumber(String ligneNumber) {
        this.ligneNumber = ligneNumber;
    }

    public void setLigne12(String ligne12) {
        this.ligne12 = ligne12;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public void setCreationDate(LocalDate creationDate) {
        this.creationDate = creationDate;
    }

    public void setVendor(Vendor vendor) {
        this.vendor = vendor;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public void setProductVars(ProductVars productVars) {
        this.productVars = productVars;
    }

    public Product(String image, Long id, String prodName, String serie, String serialNumber, String description, String cover, String type, String ligneNumber, String ligne12, String reference, LocalDate creationDate, Vendor vendor, Category category, ProductVars productVars) {
        this.image = image;
        this.id = id;
        this.prodName = prodName;
        this.serie = serie;
        this.serialNumber = serialNumber;
        this.description = description;
        this.cover = cover;
        this.type = type;
        this.ligneNumber = ligneNumber;
        this.ligne12 = ligne12;
        this.reference = reference;
        this.creationDate = creationDate;
        this.vendor = vendor;
        this.category = category;
        this.productVars = productVars;
    }

    private String prodName;
    private String serie;
    private String serialNumber;
    private String description;
    private String image;
    private String cover;
    private String type;  // e.g., BBS AVS
    private String ligneNumber;
    private String ligne12;
    private String reference;
    private LocalDate creationDate;

    @ManyToOne
    @JoinColumn(name = "vendor_id")
    private Vendor vendor;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

    @OneToOne
    private ProductVars productVars;

    // getters and setters
}
