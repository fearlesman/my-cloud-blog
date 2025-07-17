package com.bjkj.hospital.servlet.departments;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.bjkj.hospital.pojo.Departments;
import com.bjkj.hospital.pojo.query.DepartmentsQuery;
import com.bjkj.hospital.pojo.result.R;
import com.bjkj.hospital.service.DepartmentService;
import com.bjkj.hospital.service.impl.DepartmentServiceImpl;
import com.github.pagehelper.PageInfo;



import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "DepartmentsChildListServlet", value = "/manage/departments/child/list")
public class ChildServlet extends HttpServlet{
    DepartmentService service = new DepartmentServiceImpl();
    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        doPost(request, response);
    }
    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {

        try {
            //收集查询参数
            DepartmentsQuery query = new DepartmentsQuery();
            String departmentPidStr = request.getParameter("departmentPid");
            if(departmentPidStr != null){
                query.setDepartmentPid(Integer.parseInt(departmentPidStr));
            }else{
                response.sendError(500,"编号不能为空");
            }
            List<Departments> departments = service.queryChild(query);
            R r = R.ok(departments);
            String json = JSON.toJSONString(r);

            response.setContentType("application/json;charset=UTF-8");
            response.getWriter().write(json);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
