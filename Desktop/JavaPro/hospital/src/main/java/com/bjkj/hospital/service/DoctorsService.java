package com.bjkj.hospital.service;

import com.bjkj.hospital.pojo.Doctors;

import com.bjkj.hospital.pojo.query.DoctorsQuery;
import com.github.pagehelper.PageInfo;

public interface DoctorsService {
    boolean add(Doctors Doctors);
    boolean delete(Integer id);
    boolean batchDelete(String[] ids);
    boolean update(Doctors Doctors);
    Doctors getById(Integer id);
    PageInfo<Doctors> query(DoctorsQuery DoctorsTitlesQuery);
}
