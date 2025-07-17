package com.bjkj.hospital.mapper;

import com.bjkj.hospital.pojo.ProfessionalTitles;
import com.bjkj.hospital.pojo.query.ProfessionalTitlesQuery;

import java.util.List;

public interface ProfessionalTitlesMapper {
    boolean add(ProfessionalTitles professionalTitles);
    boolean delete(Integer id);
    boolean update(ProfessionalTitles professionalTitles);
    ProfessionalTitles getById(Integer id);
    List<ProfessionalTitles> query(ProfessionalTitlesQuery professionalTitlesQuery);

    boolean batchDelete(String[] ids);
}
