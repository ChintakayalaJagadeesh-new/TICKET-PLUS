package com.jspiders.dao;

import com.jspiders.config.DBConfig;
import com.jspiders.entity.ShowEntity;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class ShowDaoimpl implements ShowDAO{
    @Override
    public void addShowDao(ShowEntity showEntity) {
        System.out.println("Adding show");
        Session session = DBConfig.getSession();

        Transaction transaction = session.beginTransaction();

        session.persist(showEntity);
        transaction.commit();
        session.close();
    }

    @Override
    public ShowEntity getShowDao(Long showId) {
        System.out.println("Finding Show");

        Session session = DBConfig.getSession();

        Transaction transaction = session.beginTransaction();

        ShowEntity showEntity = session.find(ShowEntity.class,showId);

        transaction.commit();

        session.close();

        return showEntity;

    }

    @Override
    public void updateShowDao() {

    }

    @Override
    public void deleteShowDao() {

    }
}
