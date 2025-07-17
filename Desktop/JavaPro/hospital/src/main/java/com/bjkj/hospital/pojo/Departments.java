package com.bjkj.hospital.pojo;

import lombok.Data;

@Data
public class Departments {

    private Integer departmentId;
    private String departmentName;
    private Integer departmentPid;
    private Integer departmentLevel;
    private String departmentPath;
    private String departmentDescription;
}
