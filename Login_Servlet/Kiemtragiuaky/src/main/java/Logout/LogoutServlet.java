package Logout;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		HttpSession session = request.getSession(false); // lấy session nếu có
		if (session != null) {
			session.invalidate(); // xóa session
		}
		response.sendRedirect("login.jsp"); // chuyển về trang login
	}
}
