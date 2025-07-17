package com.bjkj.hospital.util;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import java.io.IOException;
import java.sql.SQLException;

public class MyBatisUtil {
    private static SqlSessionFactory sqlSessionFactory;
    private static ThreadLocal<SqlSession> threadLocal = new ThreadLocal<SqlSession>();
    //类装载的时候执行，只执行一次：读取文件 初始化数据
    static{
        try {
            String resource = "mybatis-config.xml";
            sqlSessionFactory = new SqlSessionFactoryBuilder().build(Resources.getResourceAsReader(resource));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static SqlSessionFactory getSqlSessionFactory(){
        return sqlSessionFactory;
    }

    public static SqlSession getSqlSession(){
        SqlSession sqlSession = threadLocal.get();
        if(sqlSession == null){
            sqlSession = sqlSessionFactory.openSession();
            threadLocal.set(sqlSession);
        }
        return sqlSession;
    }

    public static SqlSession getSqlSession(boolean auotoCommit){
        SqlSession sqlSession = threadLocal.get();
        if(sqlSession == null){
            sqlSession = sqlSessionFactory.openSession(auotoCommit);
            threadLocal.set(sqlSession);
        }
        return sqlSession;
    }

    public static void rollback(){
        SqlSession sqlSession = threadLocal.get();
        if(sqlSession != null){
            sqlSession.rollback();
        }
    }

    public static void commitSqlSession(){
        SqlSession sqlSession = threadLocal.get();
        try {
            if(sqlSession != null ){
                if(!sqlSession.getConnection().getAutoCommit()) {
                    sqlSession.commit();
                }
                sqlSession.close();
                threadLocal.remove();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static void closeSqlSession(){
        SqlSession sqlSession = threadLocal.get();
        if(sqlSession != null){
            sqlSession.close();
            threadLocal.remove();
        }
    }
}
