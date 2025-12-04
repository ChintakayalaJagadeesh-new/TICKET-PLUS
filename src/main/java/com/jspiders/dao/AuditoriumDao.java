package com.jspiders.dao;

import com.jspiders.entity.AuditoriumEntity;

public interface AuditoriumDao {
    void addAuditoriumDao(AuditoriumEntity auditoriumEntity);

    AuditoriumEntity getAuditoriumDao(Long audiId);


    void updateAuditoriumDao();

    void deleteAuditoriumDao();
}
