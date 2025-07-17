package com.bjkj.hospital.mapper;

import com.bjkj.hospital.pojo.Departments;
import com.bjkj.hospital.pojo.query.DepartmentsQuery;

import java.util.List;

public interface DepartmentsMapper {
    List<Departments>query(DepartmentsQuery query);
}
