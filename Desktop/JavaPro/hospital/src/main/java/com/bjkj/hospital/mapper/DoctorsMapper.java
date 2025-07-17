package com.bjkj.hospital.mapper;

import com.bjkj.hospital.pojo.Doctors;
import com.bjkj.hospital.pojo.query.DoctorsQuery;

import java.util.List;

public interface DoctorsMapper {
    boolean add(Doctors Doctor);
    boolean delete(Integer id);
    boolean update(Doctors Doctor);
    Doctors getById(Integer id);
    List<Doctors> query(DoctorsQuery DoctorQuery);

    boolean batchDelete(String[] ids);
}
