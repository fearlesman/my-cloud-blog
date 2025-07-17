package com.bjkj.hospital.pojo.query;
//职称查询条件

import lombok.Data;

@Data
public class ProfessionalTitlesQuery extends QueryModel{
    private String titleName;
}
