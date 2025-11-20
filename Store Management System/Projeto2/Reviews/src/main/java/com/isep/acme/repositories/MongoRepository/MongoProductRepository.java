package com.isep.acme.repositories.MongoRepository;

import com.isep.acme.model.Product;
import com.isep.acme.model.ProductMapper;
import com.isep.acme.repositories.IRepos.IProductRepository;
import com.isep.acme.repositories.dataModels.mongo.MongoProduct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.data.neo4j.core.Neo4jTemplate;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class MongoProductRepository implements IProductRepository {

    private final ProductMapper mapper = new ProductMapper();

    @Autowired
    private MongoTemplate mongoTemplate;

    @Override
    public List<Product> findByDesignation(String designation) {
        Query query = new Query(Criteria.where("designation").is(designation));
        return mapper.toDomain( mongoTemplate.find(query,MongoProduct.class));
    }

    @Override
    public List<Product> findAll() {
        return mapper.toDomain( mongoTemplate.findAll(MongoProduct.class));
    }

    @Override
    public Optional<Product> findBySku(String sku) {
        Query query = new Query(Criteria.where("sku").is(sku));
        MongoProduct mongo = mongoTemplate.findOne(query, MongoProduct.class);
        if (mongo == null){
            Optional.empty();
        }
        return Optional.ofNullable(mapper.toDomain(mongo));
    }

    @Override
    public void deleteBySku(String sku) {
        Query query = new Query(Criteria.where("sku").is(sku));
        mongoTemplate.remove(query, MongoProduct.class);
    }

    @Override
    public Product updateBySku(String sku, Product p) {
        Query query = new Query(Criteria.where("sku").is(sku));
        Update update = new Update().set("sku", sku);
        return mapper.toDomain( mongoTemplate.findAndModify(query, update, MongoProduct.class));
    }

    @Override
    public Product save(Product product) {
        return mapper.toDomain( mongoTemplate.save(mapper.toMongo(product)));
    }

    @Override
    public Optional<Product> findById(Long productID) {
        Query query = new Query(Criteria.where("id").is(productID));
        MongoProduct mongo = mongoTemplate.findOne(query, MongoProduct.class);
        if (mongo == null){
            return Optional.empty();
        }
        return Optional.ofNullable(mapper.toDomain((mongo)));
    }
}
