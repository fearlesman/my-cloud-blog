package com.bjkj.hospital.servlet.doctor;

import com.bjkj.hospital.service.DoctorsService;
import com.bjkj.hospital.service.impl.DoctorsServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "ProfessionalBatchDeleteServlet", value = "/manage/doctor/batchdelete")
public class BatchDeleteServlet extends HttpServlet{
    DoctorsService service = new DoctorsServiceImpl();
    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        this.doPost(request,response);
    }
    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        //收集参数
        String[] ids=request.getParameterValues("id[]");
        //封装数据

        //调用服务
        boolean delete = service.batchDelete(ids);
        if(delete){
            //添加成功,转到列表页面
            response.sendRedirect(request.getContextPath()+"/manage/professional/list");
        }else{
            //添加失败
            request.setAttribute("message","删除失败");
            request.getRequestDispatcher("/manage/error.jsp").forward(request,response);
        }
    }
}
