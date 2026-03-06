<%@page import="java.sql.*"%>

<%
String email = request.getParameter("email");
String password = request.getParameter("password");

try {
    Class.forName("com.mysql.cj.jdbc.Driver");

    Connection connection = DriverManager.getConnection(
        "jdbc:mysql://localhost:3306/student",
        "root",
        "Manoj@20040429"
    );

    PreparedStatement ps = connection.prepareStatement(
        "select * from user where email=? and password=?"
    );

    ps.setString(1, email);
    ps.setString(2, password);

    ResultSet rs = ps.executeQuery();

    if(rs.next()) {
        response.sendRedirect("LandingPage.html");
    } else {
        session.setAttribute("err_msg", "Invalid Credentials");
        response.sendRedirect("jsp_demo.jsp");
    }

    rs.close();
    ps.close();
    connection.close();

} catch(Exception e) {
    e.printStackTrace();
}
%>