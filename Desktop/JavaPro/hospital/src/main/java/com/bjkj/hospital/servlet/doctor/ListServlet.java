package com.bjkj.hospital.servlet.doctor;

import com.bjkj.hospital.pojo.Doctors;
import com.bjkj.hospital.pojo.query.DoctorsQuery;
import com.bjkj.hospital.service.DoctorsService;
import com.bjkj.hospital.service.impl.DoctorsServiceImpl;
import com.github.pagehelper.PageInfo;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "DoctorListServlet", value = "/manage/doctor/list")
public class ListServlet extends HttpServlet{
    DoctorsService service = new DoctorsServiceImpl();
    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        doPost(request, response);
    }
    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        //收集查询参数
        String doctorName = request.getParameter("doctorName");
        DoctorsQuery query = new DoctorsQuery();
        query.setDoctorName(doctorName);
        try {
            String pageNumStr = request.getParameter("pageNum");
            if ((pageNumStr != null && !pageNumStr.trim().isEmpty()) ) {
                query.setPageNum(Integer.parseInt(pageNumStr));
            }
            PageInfo<Doctors> pageInfo = service.query(query);
            request.setAttribute("pageInfo", pageInfo);
            request.getRequestDispatcher("/manage/professional/list.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
