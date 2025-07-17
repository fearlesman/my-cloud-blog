package com.bjkj.hospital.service.impl;

import com.bjkj.hospital.mapper.ProfessionalTitlesMapper;
import com.bjkj.hospital.pojo.ProfessionalTitles;
import com.bjkj.hospital.pojo.query.ProfessionalTitlesQuery;
import com.bjkj.hospital.service.ProfessionalTitleService;
import com.bjkj.hospital.util.MyBatisUtil;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.ibatis.session.SqlSession;

import java.util.List;

public class ProfessionalTitleServiceImpl implements ProfessionalTitleService {
    @Override
    public boolean add(ProfessionalTitles professionalTitles) {
        SqlSession sqlSession=null;

        //读取配置核心文件
        try {
            sqlSession = MyBatisUtil.getSqlSession();
            ProfessionalTitlesMapper mapper = sqlSession.getMapper(ProfessionalTitlesMapper.class);
            boolean add=mapper.add(professionalTitles);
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
            ProfessionalTitlesMapper mapper = sqlSession.getMapper(ProfessionalTitlesMapper.class);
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
            ProfessionalTitlesMapper mapper = sqlSession.getMapper(ProfessionalTitlesMapper.class);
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
    public boolean update(ProfessionalTitles professionalTitles) {
        SqlSession sqlSession=null;

        //读取配置核心文件
        try {
            sqlSession = MyBatisUtil.getSqlSession();
            ProfessionalTitlesMapper mapper = sqlSession.getMapper(ProfessionalTitlesMapper.class);
            boolean add=mapper.update(professionalTitles);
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
    public ProfessionalTitles getById(Integer id) {
        SqlSession sqlSession=null;

        //读取配置核心文件
        try {
            sqlSession = MyBatisUtil.getSqlSession();
            ProfessionalTitlesMapper mapper = sqlSession.getMapper(ProfessionalTitlesMapper.class);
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
    public PageInfo<ProfessionalTitles> query(ProfessionalTitlesQuery professionalTitlesQuery) {
        SqlSession sqlSession=null;

        //读取配置核心文件
        try {
            sqlSession = MyBatisUtil.getSqlSession();
            ProfessionalTitlesMapper mapper = sqlSession.getMapper(ProfessionalTitlesMapper.class);
            PageHelper.startPage(professionalTitlesQuery.getPageNum(), professionalTitlesQuery.getPageSize());
            List<ProfessionalTitles> list=mapper.query(professionalTitlesQuery);
            PageInfo<ProfessionalTitles>pageInfo=new PageInfo<>(list);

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
