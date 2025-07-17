package com.bjkj.hospital.service.impl;

import com.bjkj.hospital.mapper.DepartmentsMapper;
import com.bjkj.hospital.pojo.Departments;
import com.bjkj.hospital.pojo.query.DepartmentsQuery;
import com.bjkj.hospital.service.DepartmentService;
import com.bjkj.hospital.util.MyBatisUtil;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.ibatis.session.SqlSession;

import java.util.List;

public class DepartmentServiceImpl implements DepartmentService {
    @Override
    public PageInfo<Departments> query(DepartmentsQuery query) {
        query.setDepartmentLevel(1);
        SqlSession sqlSession=null;

        //读取配置核心文件
        try {
            sqlSession = MyBatisUtil.getSqlSession();
            DepartmentsMapper mapper = sqlSession.getMapper(DepartmentsMapper.class);
            PageHelper.startPage(query.getPageNum(), query.getPageSize());
            List<Departments> list=mapper.query(query);
            PageInfo<Departments>pageInfo=new PageInfo<>(list);

            return pageInfo;

        } catch (Exception e) {
            MyBatisUtil.rollback();
            throw new RuntimeException(e);
        }finally{
            //关闭session
            MyBatisUtil.closeSqlSession();
        }
    }

    @Override
    public List<Departments> queryChild(DepartmentsQuery query) {
        query.setDepartmentLevel(2);
        SqlSession sqlSession=null;

        //读取配置核心文件
        try {
            sqlSession = MyBatisUtil.getSqlSession();
            DepartmentsMapper mapper = sqlSession.getMapper(DepartmentsMapper.class);

            return mapper.query(query);

        } catch (Exception e) {
            MyBatisUtil.rollback();
            throw new RuntimeException(e);
        }finally{
            //关闭session
            MyBatisUtil.closeSqlSession();
        }
    }
}
