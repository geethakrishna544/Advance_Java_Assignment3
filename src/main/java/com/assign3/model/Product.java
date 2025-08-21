package com.assign3.model;

import javax.persistence.*;

@Entity
@Table(name="product")
public class Product {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false)
    private String title;

    private int quantity;

    private String size;

    private String imagePath;

    private long imageSize;

    public Product() {}

    public Product(String title, int quantity, String size, String imagePath, long imageSize) {
        this.title=title; this.quantity=quantity; this.size=size; this.imagePath=imagePath; this.imageSize=imageSize;
    }

    public Long getId(){return id;}
    public String getTitle(){return title;}
    public int getQuantity(){return quantity;}
    public String getSize(){return size;}
    public String getImagePath(){return imagePath;}
    public long getImageSize(){return imageSize;}

    public void setTitle(String t){this.title=t;}
    public void setQuantity(int q){this.quantity=q;}
    public void setSize(String s){this.size=s;}
    public void setImagePath(String p){this.imagePath=p;}
    public void setImageSize(long s){this.imageSize=s;}

    @Override
    public String toString() {
        return String.format("#%d | %s | qty=%d | size=%s | image=%s | bytes=%d",
                id, title, quantity, size, imagePath, imageSize);
    }
}
