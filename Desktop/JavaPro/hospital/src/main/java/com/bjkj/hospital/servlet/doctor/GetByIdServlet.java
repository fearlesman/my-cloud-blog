package com.bjkj.hospital.servlet.doctor;

import com.bjkj.hospital.pojo.ProfessionalTitles;
import com.bjkj.hospital.service.ProfessionalTitleService;
import com.bjkj.hospital.service.impl.ProfessionalTitleServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "ProfessionalGetByIdServlet", value = "/manage/professional/getbyid")
public class GetByIdServlet extends HttpServlet{
    ProfessionalTitleService service = new ProfessionalTitleServiceImpl();
    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        this.doPost(request,response);
    }
    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        //收集参数
        String idStr=request.getParameter("id");

        //调用服务
        ProfessionalTitles professionalTitles = service.getById(Integer.parseInt(idStr));

        request.setAttribute("professionalTitles",professionalTitles);
        request.getRequestDispatcher("/manage/professional/update.jsp").forward(request,response);

    }
}
