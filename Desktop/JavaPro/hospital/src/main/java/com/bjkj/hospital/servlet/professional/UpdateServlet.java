package com.bjkj.hospital.servlet.professional;
import com.bjkj.hospital.pojo.ProfessionalTitles;
import com.bjkj.hospital.service.ProfessionalTitleService;
import com.bjkj.hospital.service.impl.ProfessionalTitleServiceImpl;

import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet(name = "ProfessionalUpdateServlet", value = "/manage/professional/update")
public class UpdateServlet extends HttpServlet{
    ProfessionalTitleService service = new ProfessionalTitleServiceImpl();
    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        this.doPost(request,response);
    }
    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        //收集参数
        String idStr=request.getParameter("id");
        String titleName = request.getParameter("titleName");
        String description = request.getParameter("description");

        //封装数据
        ProfessionalTitles professionalTitles = new ProfessionalTitles();
        professionalTitles.setId(Integer.parseInt(idStr));
        professionalTitles.setTitleName(titleName);
        professionalTitles.setDescription(description);

        //调用服务
        boolean delete = service.update(professionalTitles);
        if(delete){
            //添加成功,转到列表页面
            response.sendRedirect(request.getContextPath()+"/manage/professional/list");
        }else{
            //添加失败
            request.setAttribute("message","修改失败");
            request.getRequestDispatcher("/manage/error.jsp").forward(request,response);
        }
    }
}
