package com.bjkj.hospital.service.impl;

import com.bjkj.hospital.mapper.DoctorsMapper;
import com.bjkj.hospital.pojo.Doctors;
import com.bjkj.hospital.pojo.query.DoctorsQuery;
import com.bjkj.hospital.service.DoctorsService;
import com.bjkj.hospital.util.MyBatisUtil;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.ibatis.session.SqlSession;

import java.util.List;

public class DoctorsServiceImpl implements DoctorsService {
    @Override
    public boolean add(Doctors Doctors) {
        SqlSession sqlSession=null;

        //读取配置核心文件
        try {
            sqlSession = MyBatisUtil.getSqlSession();
            DoctorsMapper mapper = sqlSession.getMapper(DoctorsMapper.class);
            boolean add=mapper.add(Doctors);
            MyBatisUtil.commitSqlSession();
            return add;

        } catch (Exception e) {
            MyBatisUtil.rollback();
            throw new RuntimeException(e);
        }finally{
            //关闭session
            MyBatisUtil.closeSqlSession();
        }

    }

    @Override
    public boolean delete(Integer id) {
        SqlSession sqlSession=null;

        //读取配置核心文件
        try {
            sqlSession = MyBatisUtil.getSqlSession();
            DoctorsMapper mapper = sqlSession.getMapper(DoctorsMapper.class);
            boolean add=mapper.delete( id);
            MyBatisUtil.commitSqlSession();
            return add;

        } catch (Exception e) {
            MyBatisUtil.rollback();
            throw new RuntimeException(e);
        }finally{
            //关闭session
            MyBatisUtil.closeSqlSession();
        }
    }

    @Override
    public boolean batchDelete(String[] ids) {
        SqlSession sqlSession=null;

        //读取配置核心文件
        try {
            sqlSession = MyBatisUtil.getSqlSession();
            DoctorsMapper mapper = sqlSession.getMapper(DoctorsMapper.class);
            boolean add=mapper.batchDelete( ids);
            MyBatisUtil.commitSqlSession();
            return add;

        } catch (Exception e) {
            MyBatisUtil.rollback();
            throw new RuntimeException(e);
        }finally{
            //关闭session
            MyBatisUtil.closeSqlSession();
        }
    }

    @Override
    public boolean update(Doctors Doctors) {
        SqlSession sqlSession=null;

        //读取配置核心文件
        try {
            sqlSession = MyBatisUtil.getSqlSession();
            DoctorsMapper mapper = sqlSession.getMapper(DoctorsMapper.class);
            boolean add=mapper.update(Doctors);
            MyBatisUtil.commitSqlSession();
            return add;

        } catch (Exception e) {
            MyBatisUtil.rollback();
            throw new RuntimeException(e);
        }finally{
            //关闭session
            MyBatisUtil.closeSqlSession();
        }
    }

    @Override
    public Doctors getById(Integer id) {
        SqlSession sqlSession=null;

        //读取配置核心文件
        try {
            sqlSession = MyBatisUtil.getSqlSession();
            DoctorsMapper mapper = sqlSession.getMapper(DoctorsMapper.class);
            return mapper.getById( id);

        } catch (Exception e) {
            MyBatisUtil.rollback();
            throw new RuntimeException(e);
        }finally{
            //关闭session
            MyBatisUtil.closeSqlSession();
        }
    }

    @Override
    public PageInfo<Doctors> query(DoctorsQuery DoctorsQuery) {
        SqlSession sqlSession=null;

        //读取配置核心文件
        try {
            sqlSession = MyBatisUtil.getSqlSession();
            DoctorsMapper mapper = sqlSession.getMapper(DoctorsMapper.class);
            PageHelper.startPage(DoctorsQuery.getPageNum(), DoctorsQuery.getPageSize());
            List<Doctors> list=mapper.query(DoctorsQuery);
            PageInfo<Doctors>pageInfo=new PageInfo<>(list);
            return pageInfo;

        } catch (Exception e) {
            MyBatisUtil.rollback();
            throw new RuntimeException(e);
        }finally{
            //关闭session
            MyBatisUtil.closeSqlSession();
        }
    }
}
