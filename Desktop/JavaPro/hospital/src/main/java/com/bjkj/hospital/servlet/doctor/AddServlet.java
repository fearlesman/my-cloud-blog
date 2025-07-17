package com.bjkj.hospital.servlet.doctor;

import com.bjkj.hospital.pojo.Doctors;
import com.bjkj.hospital.service.DoctorsService;
import com.bjkj.hospital.service.impl.DoctorsServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "DoctorAddServlet", value = "/manage/doctor/add")
public class AddServlet extends HttpServlet{
    DoctorsService service = new DoctorsServiceImpl();
    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {

    }
    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        //收集参数
        String jobNumber = request.getParameter("jobNumber");
        String name = request.getParameter("name");
        //封装数据
        Doctors Doctors = new Doctors();
        Doctors.setJobNumber(jobNumber);
        Doctors.setName(name);
        //
        boolean add = service.add(Doctors);
        if(add){
            //添加成功,转到列表页面
            response.sendRedirect(request.getContextPath()+"/manage/professional/list");
        }else{
            //添加失败
            request.setAttribute("message","添加失败");
            request.getRequestDispatcher("/manage/professional/add.jsp").forward(request,response);
        }
    }
}
