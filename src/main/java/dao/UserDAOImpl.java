package dao;

import javax.persistence.EntityManager;

import entity.User;
import util.JpaUtils;

public class UserDAOImpl {
    public User findById(String id) {
        EntityManager em = JpaUtils.getEntityManager();
        try {
            return em.find(User.class, id);
        } finally {
            em.close();
        }
    }
}