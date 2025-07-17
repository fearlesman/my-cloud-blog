package com.bjkj.hospital.service;

import com.bjkj.hospital.pojo.ProfessionalTitles;
import com.bjkj.hospital.pojo.query.ProfessionalTitlesQuery;
import com.github.pagehelper.PageInfo;

public interface ProfessionalTitleService {

    boolean add(ProfessionalTitles professionalTitles);
    boolean delete(Integer id);
    boolean batchDelete(String[] ids);
    boolean update(ProfessionalTitles professionalTitles);
    ProfessionalTitles getById(Integer id);
    PageInfo<ProfessionalTitles> query(ProfessionalTitlesQuery professionalTitlesQuery);
}
