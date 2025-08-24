package org.example.dao;

import org.example.model.User;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.springframework.stereotype.Component;

import javax.transaction.Transactional;

@Component
public class UserDao {

    @Transactional
    public User getUserById(){
        User user = null;
        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(User.class)
                .buildSessionFactory();

        Session session = factory.getCurrentSession();
        try {
            session.beginTransaction();

            user = session.get(User.class, 1); // fetch user with id 1
            System.out.println(user.getName());

            session.getTransaction().commit();
        } finally {
            factory.close();
        }

        return user;
    }

}
