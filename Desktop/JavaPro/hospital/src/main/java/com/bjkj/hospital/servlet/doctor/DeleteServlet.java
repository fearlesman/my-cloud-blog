package com.bjkj.hospital.servlet.doctor;

import com.bjkj.hospital.service.ProfessionalTitleService;
import com.bjkj.hospital.service.impl.ProfessionalTitleServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "ProfessionalDeleteServlet", value = "/manage/professional/delete")
public class DeleteServlet extends HttpServlet{
    ProfessionalTitleService service = new ProfessionalTitleServiceImpl();
    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        this.doPost(request,response);
    }
    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        //收集参数
        String idStr=request.getParameter("id");

        //封装数据

        //调用服务
        boolean delete = service.delete(Integer.parseInt(idStr));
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
