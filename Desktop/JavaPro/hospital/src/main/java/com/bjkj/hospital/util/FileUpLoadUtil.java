package com.bjkj.hospital.util;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.Part;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.UUID;

public class FileUpLoadUtil {
    public static String upload(HttpServletRequest request) throws IOException, ServletException {
        Part part=request.getPart("head");

        if(part.getSize()>0) {
            String submittedFileName = part.getSubmittedFileName();
            int index = submittedFileName.lastIndexOf(".");
            String fileName = submittedFileName.substring(index + 1);
            fileName = UUID.randomUUID().toString() + "." + fileName;
            //项目运行目录
            String realPath = request.getServletContext().getRealPath("");
            System.out.println(realPath);
            //路径不存在就创建目录
            File file = new File(realPath + "upload");
            if (!file.exists()) {
                file.mkdir();
            }
            //复制文件
            part.write(realPath + "upload/" + fileName);
            Files.copy(part.getInputStream(), new File("D:/mydesk/work/java/hospital/src/main/webapp/upload/" + fileName).toPath());
            return "upload/" + fileName;
        }
        return null;
    }
}
