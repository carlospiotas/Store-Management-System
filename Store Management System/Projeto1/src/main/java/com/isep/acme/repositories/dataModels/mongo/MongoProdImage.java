package com.isep.acme.repositories.dataModels.mongo;

import com.isep.acme.model.ImageDTO;
import com.isep.acme.model.Product;
import org.bson.types.Binary;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import javax.annotation.Resource;
import javax.persistence.Lob;

@Document
public class MongoProdImage {

    @Id
    private String id;

    private String productSku;

    @Field("image")
    private Resource image;




    public MongoProdImage( Product product, Resource image){
        this.productSku = product.getSku();
        //addImage(image);;

    }




    public MongoProdImage() {

    }

    private void setProduct(Product product) {
    }




    /*public ImageDTO toDto() {
        return new ImageDTO(this.id, productSku);
    }*/

}
