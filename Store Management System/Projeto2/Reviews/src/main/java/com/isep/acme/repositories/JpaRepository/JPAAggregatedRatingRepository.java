package com.isep.acme.repositories.JpaRepository;

import com.isep.acme.model.AggregatedRating;
import com.isep.acme.model.Product;
import com.isep.acme.repositories.IRepos.IAggregatedRatingRepository;
import com.isep.acme.repositories.dataModels.JPA.AggregatedRatingJPA;
import org.springframework.beans.factory.annotation.Autowired;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.transaction.Transactional;
import java.util.Optional;

public class JPAAggregatedRatingRepository implements IAggregatedRatingRepository {

    @Autowired
    @PersistenceContext
    EntityManager em;

    @Override
    public Optional<AggregatedRating> findByProductId(Product product) {
        try {
            Query query = em.createQuery("SELECT a FROM AggregatedRatingJPA a WHERE a.product=:product");
            query.setParameter("product", product);
            AggregatedRatingJPA agj = (AggregatedRatingJPA) query.getSingleResult();

            if (agj == null) {
                return Optional.empty();
            } else {
                return Optional.of(agj.toModel());
            }
        }catch (NoResultException e){
            return Optional.empty();
        }
    }

    @Override
    @Transactional
    public Optional<AggregatedRating> save(AggregatedRating ag) {
        AggregatedRatingJPA agj = new AggregatedRatingJPA(ag);
        em.persist(agj);
        em.flush();
        return Optional.of(agj.toModel());
    }
}
