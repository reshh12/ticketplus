package com.jspiders.dao;

import com.jspiders.entity.AuditoriumEntity;

public interface AuditoriumDAO {
    void addAuditorium(AuditoriumEntity auditoriumEntity);
    AuditoriumEntity getAuditorium(Long audiId);
    void updateAuditorium(Long audiId);
    void deleteAuditorium(Long audiId);
}