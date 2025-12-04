package com.jspiders.dao;

import com.jspiders.entity.ShowEntity;

public interface ShowDAO {

    void addShowDao(ShowEntity showEntity);

    ShowEntity getShowDao(Long showId);

    void updateShowDao();

    void deleteShowDao();
}
