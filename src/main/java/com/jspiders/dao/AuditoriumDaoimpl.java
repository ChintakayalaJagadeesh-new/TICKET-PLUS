package com.jspiders.dao;

import com.jspiders.config.DBConfig;
import com.jspiders.entity.AuditoriumEntity;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class AuditoriumDaoimpl implements AuditoriumDao {
    @Override
    public void addAuditoriumDao(AuditoriumEntity auditoriumEntity) {
        System.out.println("Adding Movie");
        Session session = DBConfig.getSession();

        Transaction transaction = session.beginTransaction();

        session.persist(auditoriumEntity);
        transaction.commit();
        session.close();
    }

    @Override
    public AuditoriumEntity getAuditoriumDao(Long audiId) {
        Session session = DBConfig.getSession();

        Transaction transaction = session.beginTransaction();

        AuditoriumEntity auditoriumEntity = session.find(AuditoriumEntity.class,audiId);

        transaction.commit();

        session.close();

        return auditoriumEntity;

    }

    @Override
    public void updateAuditoriumDao() {

    }

    @Override
    public void deleteAuditoriumDao() {

    }
}
