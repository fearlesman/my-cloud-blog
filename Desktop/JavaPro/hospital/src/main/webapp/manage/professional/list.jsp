<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%
    String contextPath = request.getContextPath();
    String basePath = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort()
            + contextPath + "/manage/" ;
%>
<html>
<base href="<%=basePath%>">
<head>
    <script src="https://apps.bdimg.com/libs/jquery/2.1.4/jquery.min.js"></script>
    <meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <meta name="viewport" content="width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=no" />
    <meta name="renderer" content="webkit">
    <title>职称列表</title>
    <link rel="stylesheet" href="css/pintuer.css">
    <link rel="stylesheet" href="css/admin.css">
    <script src="js/jquery.js"></script>
    <script src="js/pintuer.js"></script>
    <script type="text/javascript">
        //搜索
        function changesearch(pageNum){
            $("#pageNum").val(pageNum);
            document.getElementById("listform").submit();
        }

        //删除
        function del(id){
            if(confirm("您确定要删除吗?")){
                $("#professionalTitlesId").val(id);
                $("#listform").attr("action","professional/delete");
                document.getElementById("listform").submit();
            }
        }

        //全选
        $(function (){
            $("#checkall").click(function(){
                $("input[name='id[]']").each(function(){
                    if ($("#checkall").prop("checked")) {
                        this.checked = true;
                    }
                    else {
                        this.checked = false;
                    }
                });
            })
        })

        //批量删除
        function DelSelect(){
            var Checkbox=false;
            $("input[name='id[]']").each(function(){
                if (this.checked==true) {
                    Checkbox=true;
                }
            });
            if (Checkbox){
                var t=confirm("您确认要删除选中的内容吗？");
                if (t==false) return false;
                $("#listform").attr("action","professional/batchdelete");
                $("#listform").submit();
            }
            else{
                alert("请选择您要删除的内容!");
                return false;
            }
        }


    </script>
</head>
<body>
<form method="post" action="professional/list" id="listform">
    <input type="hidden" name="pageNum" id="pageNum">
    <input type="hidden" name="id" id="professionalTitlesId">
    <div class="panel admin-panel">
        <div class="panel-head"><strong class="icon-reorder"> 内容列表</strong> <a href="" style="float:right; display:none;">添加字段</a></div>
        <div class="padding border-bottom">
            <ul class="search" style="padding-left:10px;">
                <li> <a class="button border-main icon-plus-square-o" href="professional/add.jsp"> 添加职称</a> </li>
                <li>搜索：</li>
                <li>
                    <input type="text" placeholder="请输入搜索关键字" name="titleName" class="input" style="width:250px; line-height:17px;display:inline-block" />
                    <a href="javascript:void(0)" class="button border-main icon-search" onclick="changesearch()" > 搜索</a></li>
            </ul>
        </div>
        <table class="table table-hover text-center">
            <tr>
                <th width="100" style="text-align:left; padding-left:20px;">ID</th>
                <th>名称</th>
                <th>描述</th>
                <th width="310">操作</th>
            </tr>
            <volist name="list" id="vo">
                <c:forEach items="${requestScope.pageInfo.list}" var="professionalTitles">
                    <tr>
                        <td style="text-align:left; padding-left:20px;">
                            <input type="checkbox" name="id[]" value="${professionalTitles.id}" />
                            ${professionalTitles.id}</td>
                        <td>${professionalTitles.titleName}</td>
                        <td>${professionalTitles.description}</td>
                        <td>
                            <div class="button-group">
                            <a class="button border-main" href="professional/getbyid?id=${professionalTitles.id}">
                            <span class="icon-edit">修改</span></a>
                            <a class="button border-red" href="javascript:void(0)"
                               onclick="return del(${professionalTitles.id})">
                            <span class="icon-trash-o"></span> 删除</a>
                            </div>
                        </td>
                    </tr>
                </c:forEach>

                <tr>
                    <td style="text-align:left; padding:19px 0;padding-left:20px;"><input type="checkbox" id="checkall"/>
                        全选 </td>
                    <td colspan="7" style="text-align:left;padding-left:20px;">
                        <a href="javascript:void(0)" class="button border-red icon-trash-o" style="padding:5px 15px;" onclick="DelSelect()"> 删除</a>

                    </td>
                </tr>
                <tr>
                    <td colspan="8">
                        <div class="pagelist">
                            <a href="javascript:changesearch(${requestScope.pageInfo.prePage})">上一页</a>
                            <c:forEach items="${requestScope.pageInfo.navigatepageNums}" var="i">
                                <c:if test="${i==requestScope.pageInfo.pageNum}">
                                    <span class="current">${i}</span>
                                </c:if>
                                <c:if test="${i!=requestScope.pageInfo.pageNum}">
                                        <a href="javascript:changesearch(${i})">${i}</a>
                                </c:if>
                            </c:forEach>

                            <a href="javascript:changesearch(${requestScope.pageInfo.nextPage})">下一页</a>
                            <a href="javascript:changesearch(${requestScope.pageInfo.pages})">尾页</a>
                        </div>
                    </td>
                </tr>
        </table>
    </div>
</form>
</body>
</html>
