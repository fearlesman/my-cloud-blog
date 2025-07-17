package com.bjkj.hospital.pojo;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
@Data
public class Doctors {
    private int doctorId;
    private String jobNumber;
    private String password;
    private String name;
    private String avatar;
    private String phone;
    private String email;
    private String introduction;
    private BigDecimal registrationFee;
    private Date entryDate;
    private int departmentId;
    private int professionalTitleId;
    private int state;
    private Departments department;
    private ProfessionalTitles professionalTitle;

}
