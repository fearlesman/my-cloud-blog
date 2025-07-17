package com.bjkj.hospital.servlet.professional;
import com.bjkj.hospital.pojo.ProfessionalTitles;
import com.bjkj.hospital.service.ProfessionalTitleService;
import com.bjkj.hospital.service.impl.ProfessionalTitleServiceImpl;

import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet(name = "ProfessionalBatchDeleteServlet", value = "/manage/professional/batchdelete")
public class BatchDeleteServlet extends HttpServlet{
    ProfessionalTitleService service = new ProfessionalTitleServiceImpl();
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
