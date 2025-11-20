package com.isep.acme.repositories.JpaRepository;

import com.isep.acme.model.Rating;
import com.isep.acme.repositories.IRepos.IRatingRepository;
import com.isep.acme.repositories.dataModels.JPA.RatingJPA;
import org.springframework.beans.factory.annotation.Autowired;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.transaction.Transactional;
import java.util.Optional;

public class JPARatingRepository implements IRatingRepository {

    @Autowired
    @PersistenceContext
    EntityManager em;

    @Override
    public Optional<Rating> findByRate(Double rate) {
        try {
            Query query = em.createQuery("SELECT r FROM RatingJPA r WHERE r.rate=:rate");
            query.setParameter("rate", rate);
            RatingJPA rj = (RatingJPA) query.getSingleResult();
            if (rj == null) {
                return Optional.empty();
            } else {
                return Optional.of(rj.toModel());
            }
        }catch (NoResultException e){
            return Optional.empty();
        }
    }

    @Override
    @Transactional
    public Optional<Rating> save(Rating rating) {
        RatingJPA rj = new RatingJPA(rating);
        em.persist(rj);
        em.flush();
        return Optional.ofNullable(rj.toModel());
    }
}
