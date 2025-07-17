package com.bjkj.hospital.servlet.professional;
import com.bjkj.hospital.pojo.ProfessionalTitles;
import com.bjkj.hospital.pojo.query.ProfessionalTitlesQuery;
import com.bjkj.hospital.service.ProfessionalTitleService;
import com.bjkj.hospital.service.impl.ProfessionalTitleServiceImpl;
import com.github.pagehelper.PageInfo;

import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet(name = "ProfessionalListServlet", value = "/manage/professional/list")
public class ListServlet extends HttpServlet{
    ProfessionalTitleService service = new ProfessionalTitleServiceImpl();
    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        doPost(request, response);
    }
    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        //收集查询参数
        String titleName = request.getParameter("titleName");
        ProfessionalTitlesQuery query = new ProfessionalTitlesQuery();
        query.setTitleName(titleName);

        try {
            String pageNumStr = request.getParameter("pageNum");
            if ((pageNumStr != null && !pageNumStr.trim().isEmpty()) ) {
                query.setPageNum(Integer.parseInt(pageNumStr));
            }
            PageInfo<ProfessionalTitles> pageInfo = service.query(query);
            request.setAttribute("pageInfo", pageInfo);
            request.getRequestDispatcher("/manage/professional/list.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
