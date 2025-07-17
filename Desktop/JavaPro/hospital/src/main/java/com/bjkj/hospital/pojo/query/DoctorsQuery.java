package com.bjkj.hospital.pojo.query;

import lombok.Data;

@Data
public class DoctorsQuery extends QueryModel{
    private String doctorName;
    private String doctorid;
    private String doctorEmail;
    private String doctorDescription;
}
