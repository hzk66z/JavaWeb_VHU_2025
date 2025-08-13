package web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.LoginBean;

import java.io.IOException;

import database.LoginDao;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private LoginDao loginDao;

	public void init() {
		loginDao = new LoginDao();
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String username = request.getParameter("username");
		String password = request.getParameter("password");
		LoginBean loginBean = new LoginBean();
		loginBean.setUsername(username);
		loginBean.setPassword(password);

		try {
			if (loginDao.validate(loginBean)) {
				// Lưu username vào session khi đăng nhập thành công
				HttpSession session = request.getSession();
				session.setAttribute("username", username);

				response.sendRedirect("product"); // chuyển đến trang quản lý sản phẩm
			} else {
				// Nếu đăng nhập không thành công, có thể lưu thông báo lỗi vào session hoặc
				// request
				HttpSession session = request.getSession();
				session.setAttribute("loginError", "Tên đăng nhập hoặc mật khẩu không đúng!");
				response.sendRedirect("login.jsp");
			}
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
	}

}
