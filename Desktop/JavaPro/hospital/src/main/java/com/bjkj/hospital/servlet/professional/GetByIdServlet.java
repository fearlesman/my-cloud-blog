package com.bjkj.hospital.servlet.professional;
import com.bjkj.hospital.pojo.Doctors;
import com.bjkj.hospital.service.DoctorsService;
import com.bjkj.hospital.service.impl.DoctorsServiceImpl;

import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet(name = "DoctorGetByIdServlet", value = "/manage/doctor/getbyid")
public class GetByIdServlet extends HttpServlet{
    DoctorsService service = new DoctorsServiceImpl();
    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        this.doPost(request,response);
    }
    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        //收集参数
        String idStr=request.getParameter("id");

        //调用服务
        Doctors Doctorss = service.getById(Integer.parseInt(idStr));

        request.setAttribute("Doctorss",Doctorss);
        request.getRequestDispatcher("/manage/professional/update.jsp").forward(request,response);

    }
}
