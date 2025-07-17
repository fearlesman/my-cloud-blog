package com.bjkj.hospital.service;

import com.bjkj.hospital.pojo.Departments;
import com.bjkj.hospital.pojo.query.DepartmentsQuery;
import com.github.pagehelper.PageInfo;

import java.util.List;

public interface DepartmentService {

    PageInfo<Departments> query(DepartmentsQuery query);

    List<Departments> queryChild(DepartmentsQuery query);
}
