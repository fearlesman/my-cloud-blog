package com.bjkj.hospital.servlet.departments;

import com.bjkj.hospital.pojo.Departments;
import com.bjkj.hospital.pojo.query.DepartmentsQuery;
import com.bjkj.hospital.service.DepartmentService;
import com.bjkj.hospital.service.impl.DepartmentServiceImpl;
import com.github.pagehelper.PageInfo;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "DepartmentsListServlet", value = "/manage/departments/list")
public class ListServlet extends HttpServlet{
    DepartmentService service = new DepartmentServiceImpl();
    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        doPost(request, response);
    }
    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        //收集查询参数
        String titleName = request.getParameter("departmentName");
        DepartmentsQuery query = new DepartmentsQuery();
        query.setDepartmentName(titleName);

        try {
            String pageNumStr = request.getParameter("pageNum");
            if ((pageNumStr != null && !pageNumStr.trim().isEmpty()) ) {
                query.setPageNum(Integer.parseInt(pageNumStr));
            }
            PageInfo<Departments> pageInfo = service.query(query);
            request.setAttribute("pageInfo", pageInfo);
            request.getRequestDispatcher("/manage/departments/list.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
