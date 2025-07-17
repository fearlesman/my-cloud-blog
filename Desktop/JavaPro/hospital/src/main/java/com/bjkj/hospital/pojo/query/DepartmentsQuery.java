package com.bjkj.hospital.pojo.query;
//职称查询条件

import lombok.Data;

@Data
public class DepartmentsQuery extends QueryModel{
    private String departmentName;
    private Integer departmentLevel;
    private  Integer departmentPid;
}
