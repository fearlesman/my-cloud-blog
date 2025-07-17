package com.bjkj.hospital.servlet.professional;
import com.bjkj.hospital.pojo.ProfessionalTitles;
import com.bjkj.hospital.service.ProfessionalTitleService;
import com.bjkj.hospital.service.impl.ProfessionalTitleServiceImpl;

import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet(name = "ProfessionalAddServlet", value = "/manage/professional/add")
public class AddServlet extends HttpServlet{
    ProfessionalTitleService service = new ProfessionalTitleServiceImpl();
    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {

    }
    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        //收集参数
        String titleName = request.getParameter("titleName");
        String description = request.getParameter("description");
        //封装数据
        ProfessionalTitles professionalTitles = new ProfessionalTitles();
        professionalTitles.setTitleName(titleName);
        professionalTitles.setDescription(description);
        //
        boolean add = service.add(professionalTitles);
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
